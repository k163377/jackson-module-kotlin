# @JvmExposeBoxed の調査と再開手順

2026-12-18 時点。`3.3` の `4e7b5c50` から開始し、`4bdd4cb2` で[テストを1ファイル追加](src/test/kotlin/tools/jackson/module/kotlin/kogeraIntegration/ser/valueClass/WithoutCustomSerializeMethodJvmExposeBoxedTest.kt)した。**値クラスを直接書き出すテストは通る。値クラスを持つ `Src` の書き出しは getter の衝突で止まる。** 本体は未変更。

| 対象 | 件数 | 結果 |
| --- | ---: | --- |
| [元のテスト](src/test/kotlin/tools/jackson/module/kotlin/kogeraIntegration/ser/valueClass/WithoutCustomSerializeMethodTest.kt) | 10 | 全件成功 |
| 注釈付きの値クラス単体と `toStringTest` | 8 | 元と同じ JSON |
| 注釈付きの `Src` の `withoutNull` と `withNull` | 2 | `expectFailure<InvalidDefinitionException>` で既知の失敗を確認 |

JDK 21、databind 3.3.1-SNAPSHOT、Kotlin 2.2.21 と 2.5.0 でそれぞれ計20件、失敗・スキップとも0件。最後の2件も集計上は成功になる。期待する JSON はブロック内に残してあり、例外が出なくなると [expectFailure](src/test/kotlin/tools/jackson/module/kotlin/test/TestHelpers.kt) が修正を知らせる。

## 衝突の再現

```kotlin
@JvmExposeBoxed @JvmInline
value class NonNullObject(val v: String)

@JvmExposeBoxed
data class Src(val nnoNn: NonNullObject) // 実際のテストから該当箇所を抜粋
```

テストの `Src` を `javap -v` で調べると、2つのメソッドが存在する。どちらも `ACC_PUBLIC, ACC_FINAL` で、`ACC_SYNTHETIC` と `ACC_BRIDGE` は付かない。

| JVM メソッド | 戻り値 | プロパティ名の決まり方 |
| --- | --- | --- |
| `getNnoNn-wOgbaDs()` | `String` | 既定設定では Kotlin モジュールが `-` 以降を取り除く |
| `getNnoNn()` | `NonNullObject` | 通常の JavaBeans getter として認識される |

[KotlinNamesAnnotationIntrospector.findImplicitPropertyName](src/main/kotlin/tools/jackson/module/kotlin/KotlinNamesAnnotationIntrospector.kt) から `getterNameFromJava` をたどると、両方が `nnoNn` の候補になる理由が分かる。Kotlin 2.5.0 で例外を直接確認すると `Conflicting getter definitions for property "nnoNn"`。この段階で止まるので、boxed getter の採用によるリフレクション削減や性能改善は未確認。

## 再実行

リポジトリ直下で実行する。PowerShell では `./mvnw` を `.\mvnw.cmd` に置き換える。Kotlin の版を切り替えるときには `clean` を含める。

```sh
./mvnw -nsu clean test -Dversion.kotlin=2.2.21 -Dtest=WithoutCustomSerializeMethodTest,WithoutCustomSerializeMethodJvmExposeBoxedTest
./mvnw -nsu clean test -Dversion.kotlin=2.5.0 -Dtest=WithoutCustomSerializeMethodTest,WithoutCustomSerializeMethodJvmExposeBoxedTest
javap -v -classpath target/test-classes 'tools.jackson.module.kotlin.kogeraIntegration.ser.valueClass.WithoutCustomSerializeMethodJvmExposeBoxedTest$Src'
```

## 続きを進めるとき

1. 同じ Kotlin プロパティの boxed getter がある場合に候補を一つに絞れるかを調べる。片方しかない従来の getter や明示的な注釈を壊さないことを確認する。マングルのハッシュ部分は固定しない。[KotlinAnnotationIntrospector](src/main/kotlin/tools/jackson/module/kotlin/KotlinAnnotationIntrospector.kt) の再ボックス化も確認対象。
2. `Src` の2件で `expectFailure` を外し、元の JSON と一致することを確かめる。`null` を包んだ値クラスと、プロパティ自体が `null` の場合を維持する。
3. テストの形式を確認するため、ここでは最初の1ファイルで止めている。今後も元のパッケージで `…JvmExposeBoxedTest` とし、ファイルに `@file:OptIn(ExperimentalStdlibApi::class)` を付ける。逆シリアライズ側は [ValueClasses.kt](src/test/kotlin/tools/jackson/module/kotlin/kogeraIntegration/deser/valueClass/ValueClasses.kt) を共有しており、同名のトップレベルクラスを複製できない。注釈版の置き場所は未決定。

別テーマの [StrictNullChecks の検証と試作](https://github.com/k163377/jackson-module-kotlin/blob/codex/strict-null-checks-1064/nested-strict-null-checks-1064/README.md) は `3.x` ベース。
