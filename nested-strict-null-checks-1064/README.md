# StrictNullChecks と入れ子の null

2026-12-18 時点。**#1064 の誤拒否は databind 3.4 の修正を含む環境で解消する。一方、内側の非 null 要素は検査されない。** Kotlin 側の15試作はいずれも採用保留。通常のビルド対象に加えたのは [GitHub1064.kt](../src/test/kotlin/tools/jackson/module/kotlin/test/github/GitHub1064.kt) の回帰テストだけで、試作は個別のパッチにした。

[再実行と試作の取り出し方](REPLAY.md) · [48ケースの結果](observations/real.tsv) · [databind 側の試作](databind/README.md) · [別ブランチの JvmExposeBoxed](https://github.com/k163377/jackson-module-kotlin/blob/codex/jvm-expose-boxed/JvmExposeBoxed.md)

## 解消したことと残っていること

[上流 #1064](https://github.com/FasterXML/jackson-module-kotlin/issues/1064) の `List<Map<String, Any?>>` では、リストの要素である Map は非 null でも、Map の値は null を許す。以前は Kotlin が直下に指定した `contentNulls = FAIL` が内側に漏れ、`[{"target":null}]` まで拒否していた。[databind #5742](https://github.com/FasterXML/jackson-databind/issues/5742) の修正により、`StdDeserializer._contentProperty` が内側の設定を分けるようになった。

これで外側の `FAIL` が内側まで偶然効いていたケースも通るようになった。[KotlinNamesAnnotationIntrospector.findSetterInfo](../src/main/kotlin/tools/jackson/module/kotlin/KotlinNamesAnnotationIntrospector.kt) が渡しているのは直下の情報だけで、内側の Kotlin 型は判定に使われていない。

[Levels.kt](probes/Levels.kt) で `data class Dto(val v: …)` の `v` に対して、外側と内側に別々に null を置いた。Kotlin モジュールは無改造の `6d01b195`、標準設定。左から順に databind 3.4.0-SNAPSHOT の [修正前 build 32](observations/levels-32.tsv) と [修正後 build 55](observations/levels-55.tsv) の結果を示す。

| 宣言型 | `[null]` 前 → 後 | `[[null]]` 前 → 後 | Kotlin 型に従った内側の判定 |
| --- | --- | --- | --- |
| `List<List<Int>>` | 拒否 → 拒否 | 拒否 → **受理** | 拒否すべき |
| `List<List<Int?>>` | 拒否 → 拒否 | 拒否 → **受理** | 受理で正しい |
| `List<List<Int>?>` | 受理 → 受理 | 受理 → **受理** | 拒否すべき |
| `List<List<Int?>?>` | 受理 → 受理 | 受理 → 受理 | 受理で正しい |

#1064 の回帰テスト8件は上の検査拡張と独立に扱える。`wrapped`・`unwrapped`、List・配列・3段の入れ子で以前誤拒否された6件と、元から正しい2件を収録した。`3.x` の `6fccb868` にこの8件を加え、JDK 21、Kotlin 2.3.21、databind build 55 で Maven の全テストを実行した。748件中失敗・エラー0件、スキップ6件。2026-12-18 確認時点で #1064 と [PR #1267](https://github.com/FasterXML/jackson-module-kotlin/pull/1267) は open、databind #5742 は closed。

## 何を合格条件にするか

- Kotlin の生成用パラメータについて、Collection とオブジェクト配列の要素、Map の値を階層ごとに判定する。非 null と確定できた段だけ `FAIL` を補う。nullable の段で `SET` を強制すると利用者の設定を消してしまう。
- 明示的な `@JsonSetter(contentNulls = …)` はその直下で優先する。その他の段では Kotlin の非 null 制約、型別設定、全体の既定の順に試す。`StrictNullChecks` 無効時や独自の変換、モジュール登録順も比較する。
- 3.4 で型どおりの拒否が増えることは許容する。正当な入力を拒否する、値が変わる、既存の検査が消える、という退行は許容しない。既存の見逃しが残る場合は明記する。
- オブジェクト構築後の全走査、値ごとの解決、reader をまたぐ可変状態を避ける。性能は [JMH](benchmark/README.md) で測る。計測結果はまだない。

## 15試作の比較

[Claude アーティファクト「入れ子 StrictNullChecks 試作の比較」](https://claude.ai/artifact/RNUFwHVA3xG4fYBM3h3w8t)（保存時の閲覧権限は所有者のみ）。2026-12-13 の最終版では下表の6方式に絞り、見逃しが起きる Kotlin のコード例と databind 内部への依存を比較している。退行が出た方式も含む全15試作の結果は [48ケースの比較表](observations/real.tsv) で確認できる。

**追記**　内容デシリアライザが未指定のときだけ独自変換を提供する例で、アーティファクトの `copy` 欄は「記録なし」となっている。[追加検証の結果](observations/copy/Paths.log)、通常引数と委譲引数では独自変換が失われ、`@JsonAnySetter` では維持された。

[Real.kt](probes/Real.kt) の48ケースで退行を観測しなかった6案を先に比較する。全案が標準の `List<List<Int>>` の `[[null]]` を拒否できた。一方、独自デシリアライザを持つ葉では全案が見逃した。下表の「独自変換」は、この48ケースとは別の [Paths.kt](probes/Paths.kt) と [Deep.kt](probes/Deep.kt) で確認した。

| 試作 | どこで処理を補うか | 見逃しや互換性の問題 |
| --- | --- | --- |
| [refine](main/refine.patch) | `refineDeserializationType` で内容ハンドラを設定 | 後から優先度の高い Introspector を加えると検査が抜ける。独自変換も変わる |
| [after](main/after.patch) | `KotlinValueInstantiator` の構築時に引数のデシリアライザを設定 | `updateBuilder` から設定済みに見える。独自変換も変わる。値の事後走査を行うのは `post` |
| [copy](main/copy.patch) | `CreatorProperty` を複製し、返す型を変更 | 深い `@JsonAnySetter` の値を見逃す。通常引数と委譲引数で独自変換が変わる |
| [build](main/build.patch) | `BeanDeserializerBuilder.build` 直前に設定 | 後段の modifier と干渉し、ビルダーを差し替えると検査が抜ける |
| [scope](main/scope.patch) | 標準実装に絞って `PropertyMetadata.withNulls` を階層移動として扱う | 独自処理によるメタデータの複製でも `SKIP` が `FAIL` に変わる |
| [bind](main/bind.patch) | 選択済みの標準デシリアライザの `withResolved` 等で内容を補う | `EnumMap` 等で見逃す。`@JsonAnySetter` で独自変換が変わる。型ごとに内部 API へ依存する |

### 正常な入力で結果が変わる例

[Paths.kt](probes/Paths.kt) は内容ハンドラが未指定のときにだけ `modifyCollectionDeserializer` から独自変換を返す。入力は `[[1]]` で、変換が効くと `[[47]]` になる。仮のハンドラが見えると変換側が処理を見送る。どちらの登録順でも以下の結果だった。数値は一番内側の値。

| 試作 | 通常引数 | 委譲引数 | `@JsonAnySetter` |
| --- | ---: | ---: | ---: |
| [無改造](observations/base/Paths.log) | 47 | 47 | 47 |
| [claude](observations/claude/Paths.log) | 1 | 47 | 1 |
| [refine](observations/refine/Paths.log)・[after](observations/after/Paths.log)・[build](observations/build/Paths.log) | 1 | 1 | 1 |
| [copy](observations/copy/Paths.log) | 1 | 1 | 47 |
| [md](observations/md/Paths.log)・[scope](observations/scope/Paths.log) | 47 | 47 | 47 |
| [bind](observations/bind/Paths.log) | 47 | 47 | 1 |

`scope` も別の [複製処理](observations/scope/Deep.log) で、[無改造](observations/base/Deep.log) の `[[[1]]]` が `[[[42]]]` に変わった。単一の比較で安全とは判断できない。

### 48ケースで退行を確認した案

| 試作 | 採用を見送った例 |
| --- | --- |
| [claude 最終版](main/claude.patch) | `Grouped<Int?>` の `Map<String, List<T>>` で正当な null を拒否。`Tagged<Tag, E> : ArrayList<E>` も `Tag` と `E` を取り違える。[専用テスト](tests/claude.patch) と [比較用テスト](tests/refine.patch) は範囲が異なる |
| [first](earlier/first.patch)・[rewrite](earlier/rewrite.patch)・[explicit](earlier/explicit.patch)・[previous](earlier/previous.patch) | Claude 旧版。Guava を挟んだ `List<ImmutableList<List<Int?>>>` で正当な null を拒否 |
| [PR #1267](earlier/pr1267.patch) | Guava の誤拒否。3.4 では標準の内側も見逃す。さらに `handledType()` が null の独自デシリアライザを包むと NPE |
| [standard](main/standard.patch)・[md](main/md.patch) | null を取り除く converter の入力を変換前に拒否 |
| [post](earlier/post.patch) | 読み取り後の走査では `SKIP` や重複キーで消えた null を復元できない。明示的な `contentUsing` も妨げる |

## 再開する順序

1. #1064 の回帰テストを単独で扱う。内側の検査を増やす場合は、上の4通りと `wrapped` の `{"SourceEntity":[null]}` を合わせて確認する。
2. 継承した要素型の解決、型変数の上限、`@JsonAnySetter` の階層を独立に調べる。`T.isMarkedNullable == false` だけでは `T = Int?` を除外できない。[継承と #917 の差分](REPLAY.md#継承と型変数) も保存した。
3. 既存のハンドラ枠を使わず、標準デシリアライザの選択を変えずに各段に null 設定を渡せるかを調べる。[databind の NullsTree](databind/README.md) はそのための別試作。Kotlin 側で tree を生成する実装と結合検証はまだない。拡張点を追加するかは未決定。
4. [比較表](observations/comparison.tsv)・[差分集計](observations/deltas.tsv)・[テスト結果](observations/suites.log) と突き合わせる。以前の標準コンテナ検査では840形、3,536件中、無改造の [見逃し928件](observations/base/fuzz.out) に対して `refine` 等は0件だったが、前述の独自変換の問題はこの検査の対象外。
