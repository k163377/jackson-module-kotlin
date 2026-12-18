# databind で階層ごとの設定を渡す試作

[基点 cede3581a](https://github.com/FasterXML/jackson-databind/commit/cede3581a638b38b0bf21408d13b2eff43399e81) からの2段階の差分。Kotlin 側の15案から独立しており、どちらもテストを含む。適用後のソースツリーは元の `structured-nulls-prototype` と照合済み。

1. [01-content-property.patch](01-content-property.patch) は `7f731e3a5` 相当。葉のデシリアライザが受け取る `property.type` が null 設定だけで変わらないようにし、多相型にも内容側のプロパティを渡す。これだけで切り出して検討できる。
2. [02-nulls-tree.patch](02-nulls-tree.patch) は `82c6e6d3d` 相当。`AnnotationIntrospector.findNullsTree` でメンバーに対する `NullsTree` を返し、`PropertyMetadata` に保持する。`StdDeserializer._contentProperty` が一段下の設定を内容に渡す。標準デシリアライザの枠を先に埋めずに済む。

## 試した設計

各ノードはその位置の `Nulls` と `content`・`key` の子を持つ。型の null 許容性を解釈するのは情報源側で、databind は適用する方針を受け取る。Kotlin 以外にも型使用箇所の注釈から与えられるようにした。

```text
List<List<Int>?>   value   指定なし
                   └─ content   内側の List は nullable なので指定なし
                      └─ content   Int に対して FAIL
```

明示したプロパティ設定、tree、型別設定、全体の既定の順に適用する。`@JsonAnySetter` の Map は値の位置から、参照型は中身に降りて適用する。converter の出力型に由来する指定を入力型に流さない。`getContentNulls()` は従来の意味を保つ。

## 復元

Kotlin リポジトリのルートから実行する。隣に [jackson-databind](https://github.com/FasterXML/jackson-databind) の履歴を含むクローンがある場合の例。パッチは順に適用する。

```sh
git -C ../jackson-databind worktree add --detach ../db-tree cede3581a
git -C ../db-tree apply "$PWD/nested-strict-null-checks-1064/databind/01-content-property.patch"
git -C ../db-tree apply "$PWD/nested-strict-null-checks-1064/databind/02-nulls-tree.patch"
cd ../db-tree
./mvnw -nsu test -Djacoco.skip=true
```

databind 試作時の記録では6,068件中、失敗・エラー0件、スキップ1件。関連テストは `NestedContentNullsViewTest`、`NullsTreeTest`、`NullsTreeTypeUseTest`。今回は差分の復元を検証した。Kotlin と組み合わせた結果はまだない。

## 残る判断

- `Nulls` を直接渡すか、null 許容性の事実を渡すか。直下も tree に含めるか、既存の `findSetterInfo` を併用するか。
- Kotlin 側で有効時だけ tree を組み立て、無改造の基点、差分01のみ、両差分の3条件を同じ依存物で比較する。`3.4.0-SNAPSHOT` の同名 jar が混ざらないよう、別のローカル Maven リポジトリか [Replay.ps1](../Replay.ps1) の `-DatabindJar` を使う。`Replay.ps1` で jar を替えるだけでは Kotlin 側から tree は供給されない。
- 外部コンテナ・ルート値・複数引数の委譲 creator・多相型のキャッシュを検証する。Map のキーと値も区別する。
