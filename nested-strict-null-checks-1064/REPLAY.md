# 再実行と試作の復元

[調査の要点](README.md) に戻る。以下はリポジトリ直下で実行する。基点のコミットを参照するため、履歴を含むクローンを使う。外部の jar、手元の stash や一時ディレクトリは同梱していない。

## まず動作を確認する

```sh
./mvnw -nsu test -Dtest=GitHub1064
```

この8件には、未実装の検査を要求するケースは含めていない。4通りの比較には [Levels.kt](probes/Levels.kt) を使う。

## パッチを選んで比較する

[Replay.ps1](Replay.ps1) は作業中のファイルには触れず、`target/nested-replay-*` に Git から本体を展開し、選んだ差分を適用してコンパイルする。結果は標準出力と同ディレクトリのログに残る。PowerShell 7、`JAVA_HOME` を設定した JDK 21、[dependencies.tsv](dependencies.tsv) に記載した Maven 依存物が必要。既定の参照先は `~/.m2/repository` で、`-M2` で変更できる。Guava の2件は `Real` と `All` のときだけ必要。

```powershell
$run = './nested-strict-null-checks-1064/Replay.ps1'
& $run -Variant base   -Probe Levels
& $run -Variant base   -Probe Paths
& $run -Variant claude -Probe Paths
& $run -Variant refine -Probe Real
& $run -Variant pr1267 -Probe Pr1267
& $run -Variant bind   -Probe Fuzz
```

同名の `SNAPSHOT` でも内容が異なる。ハッシュの警告が出た場合は `-DatabindJar` や `-GuavaJar` で対象を明示できる。異なる版を意図して比較するときにも警告は出る。`Levels` で使用した databind は `3.4.0-20261120.232739-32` と `3.4.0-20261205.231046-55`。同じ jar が入手できないときは版とハッシュを記録し、同じ条件で `base` も取り直す。

| `-Probe` | 調べること |
| --- | --- |
| `Levels` | 二重 List の4つの型、外側・内側それぞれの null |
| `Real` | [48ケース](observations/real.tsv) の1列分。`base34` 列は `-Variant base`。値は出力または `!例外クラス名` |
| `Pr1267` | [無改造](observations/base/Pr1267.log) と [PR 相当](observations/pr1267/Pr1267.log) の差。`!!` は期待と異なる行。`EX` は例外の種類を問わないので実際の例外も確認する |
| `Paths`・`Deep` | 独自変換やメタデータ複製の副作用。両方のモジュール登録順や `StrictNullChecks` 無効時の比較を含む |
| `Matrix`・`Edge`・`Extra`・`Convert`・`Conv` | [比較表](observations/comparison.tsv) の各種入力、型補正、converter 等 |
| `Fuzz` | List・Set・Map・配列を深さ4まで組み合わせ、型どおりでない結果を `fuzz.out` に出力 |
| `All` | [Suite.kt](probes/Suite.kt) の5種だけを実行。`Fuzz` と diff、adv、state、guava。`Real` 等と Maven テストは別実行 |

[48ケース](observations/real.tsv) は先行調査の出力をケース名で整理したもの。今回 build 55 で `base`・`claude`・`refine`・`bind` の4列を再実行し、保存結果と照合した。その他の列も毎回再測定したわけではない。[suites.log](observations/suites.log) は先行調査で比較用テストを適用したときの集計で、このブランチのテスト件数とは異なる。

## 試作を編集できる状態にする

`main/` の9案は `6d01b195` が基点。`earlier/` の `first`・`rewrite`・`explicit`・`previous`・`post`・`pr1267` は `83b400a0` が基点。各案は独立しており、同じ場所に重ねない。PR のパッチは `a491f90e` の本体差分を比較用に取り出したもの。

```sh
git worktree add --detach ../snc-refine 6d01b195
git -C ../snc-refine apply "$PWD/nested-strict-null-checks-1064/main/refine.patch"
git -C ../snc-refine apply "$PWD/nested-strict-null-checks-1064/tests/refine.patch"
cd ../snc-refine
./mvnw -nsu test
```

- 上の例で Codex の `dde305ed` と同じ内容になる。Claude 最終版は2か所のパッチ名を `claude` に変える。現在の `3.x` 作業ツリーで確認した5ファイルと同一。元の `ff12316a` と完全に同じツリーを得る場合の基点は `83b400a0`。ビルドには #5742 修正後の databind が必要。
- `tests/` は `claude`・`refine`・`scope` の3組。`GitHub1064.kt` を新規作成するため、このブランチの先端には直接適用しない。`tests/refine.patch` を共通の比較用に使う場合は、本体の案と組み合わせを記録する。
- [databind の試作](databind/README.md) は別リポジトリ向け。[JMH の手順](benchmark/README.md) には計測用 jar の切り替え方を記載した。

## 継承と型変数

次の差分は15案の比較に含めていない。いずれも独立した古い基点から復元する。

| 基点 | 適用順 | 対象 |
| --- | --- | --- |
| `778eb739` | [テスト](earlier/related-ea024660.patch) → [実装](earlier/related-62173c0f.patch) | `Tagged<Tag, E> : ArrayList<E>` 等で実際の要素型を継承元までたどる |
| `6ae5d843` | [上限の考慮](earlier/917-bounds.patch) → [案 A](earlier/917-plan-a.patch) | reified 拡張関数で受けた呼び出し側の型をルートに伝える |
| `6ae5d843` | [上限の考慮](earlier/917-bounds.patch) → [案 B](earlier/917-plan-b.patch) | 静的にたどれる入れ子にも型を伝える。同じ `JavaType` で null 許容性が衝突する場合は上限に戻る |

[上流 #917](https://github.com/FasterXML/jackson-module-kotlin/issues/917) に関連する2案には `TypeReference` 等で呼び出し側の Kotlin 型が渡らない制約がある。
