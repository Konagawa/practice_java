package advanced;

/**
 * Java モジュールシステム (JPMS) の学習ガイド
 *
 * Java 9 で導入されたモジュールシステムについて学びます。
 * モジュールシステムは単一ファイルでは実践しにくいため、
 * このファイルでは概念の理解 + 実践手順をガイド形式で提供します。
 *
 * ■ 練習の進め方:
 *   1. まずこのファイル内の解説を読んで概念を理解する
 *   2. 下部の「実践演習」セクションの手順に従ってモジュール構成を作成する
 *   3. 各TODOを実装する
 */
public class ModulePractice {

    public static void main(String[] args) {
        System.out.println("=== Java モジュールシステム 学習ガイド ===\n");

        System.out.println("--- 1. モジュールとは ---");
        explainModuleBasics();

        System.out.println("\n--- 2. module-info.java ---");
        explainModuleInfo();

        System.out.println("\n--- 3. exports と requires ---");
        explainExportsRequires();

        System.out.println("\n--- 4. サービスプロバイダ ---");
        explainServiceProvider();

        System.out.println("\n--- 5. 実践演習 ---");
        showPracticeInstructions();
    }

    static void explainModuleBasics() {
        String explanation = """
            ■ モジュールとは
            - パッケージをグループ化し、アクセス制御を行う仕組み
            - Java 9 で導入 (Project Jigsaw)
            - JDK自体もモジュール化されている (java.base, java.sql など)

            ■ なぜモジュールが必要か
            - JAR Hell の解決（クラスパスの依存関係の曖昧さ）
            - 強いカプセル化（publicでも他モジュールからアクセス制限できる）
            - 明示的な依存関係の宣言
            - JREのカスタマイズ（jlinkで必要なモジュールだけのランタイム作成）

            ■ 主要コマンド
            - java --list-modules          : 利用可能なモジュール一覧
            - java --describe-module java.sql : モジュールの詳細情報
            - jdeps --module-path ...       : 依存関係の分析
            """;
        System.out.println(explanation);
    }

    static void explainModuleInfo() {
        String explanation = """
            ■ module-info.java
            - モジュールのルートディレクトリに配置する設定ファイル
            - モジュール名、依存関係、公開パッケージを宣言

            ■ 基本構文:

              module com.example.myapp {
                  requires java.sql;         // java.sqlモジュールに依存
                  requires java.logging;     // java.loggingモジュールに依存

                  exports com.example.myapp.api;     // このパッケージを公開
                  exports com.example.myapp.model;   // このパッケージも公開
                  // com.example.myapp.internal は公開しない → 他モジュールからアクセス不可
              }

            ■ キーワード一覧:
              - module      : モジュールの宣言
              - requires    : 依存モジュールの宣言
              - requires transitive : 推移的依存（依存先の依存も公開）
              - exports     : パッケージの公開
              - exports ... to : 特定モジュールにのみ公開
              - opens       : リフレクション用に公開
              - uses        : サービスの利用宣言
              - provides ... with : サービスの提供宣言
            """;
        System.out.println(explanation);
    }

    static void explainExportsRequires() {
        String explanation = """
            ■ exports と requires の関係

            [モジュールA]                    [モジュールB]
            module a {                       module b {
                exports a.api;       →           requires a;
            }                                }

            - モジュールAが a.api パッケージを exports
            - モジュールBが a を requires
            - → モジュールBは a.api パッケージ内のpublicクラスにアクセスできる
            - → モジュールAの他のパッケージにはアクセスできない

            ■ requires transitive の例:

            module a {
                requires transitive java.sql;  // java.sqlへの依存を公開
                exports a.api;
            }

            module b {
                requires a;
                // → java.sql も暗黙的に利用可能（transitiveにより）
            }

            ■ exports ... to の例（限定公開）:

            module a {
                exports a.internal to b;  // bモジュールだけに公開
            }
            """;
        System.out.println(explanation);
    }

    static void explainServiceProvider() {
        String explanation = """
            ■ サービスプロバイダ (SPI) パターン

            インターフェースと実装を分離し、実行時に実装を発見する仕組み。

            [サービスモジュール]
            module service.api {
                exports service.api;
            }
            // service/api/MessageService.java
            public interface MessageService {
                String getMessage();
            }

            [プロバイダモジュール]
            module service.provider {
                requires service.api;
                provides service.api.MessageService
                    with service.provider.JapaneseMessageService;
            }

            [利用モジュール]
            module app {
                requires service.api;
                uses service.api.MessageService;
            }
            // 実行時にServiceLoaderで発見:
            // ServiceLoader.load(MessageService.class)
            //     .findFirst()
            //     .ifPresent(svc -> System.out.println(svc.getMessage()));
            """;
        System.out.println(explanation);
    }

    static void showPracticeInstructions() {
        String instructions = """
            =====================================================
            ■ 実践演習: マルチモジュールプロジェクトを作ってみよう
            =====================================================

            以下のディレクトリ構成を手動で作成してください:

            module-practice/
            ├── greeting-api/
            │   └── src/
            │       ├── module-info.java
            │       └── greeting/api/
            │           └── GreetingService.java
            ├── greeting-jp/
            │   └── src/
            │       ├── module-info.java
            │       └── greeting/jp/
            │           └── JapaneseGreeting.java
            ├── greeting-en/
            │   └── src/
            │       ├── module-info.java
            │       └── greeting/en/
            │           └── EnglishGreeting.java
            └── app/
                └── src/
                    ├── module-info.java
                    └── app/
                        └── Main.java

            --- TODO 1: greeting-api モジュール ---

            // module-info.java
            module greeting.api {
                exports greeting.api;
            }

            // greeting/api/GreetingService.java
            // TODO: インターフェースを定義
            // String greet(String name); メソッドを持つ

            --- TODO 2: greeting-jp モジュール ---

            // module-info.java
            module greeting.jp {
                requires greeting.api;
                provides greeting.api.GreetingService
                    with greeting.jp.JapaneseGreeting;
            }

            // greeting/jp/JapaneseGreeting.java
            // TODO: GreetingServiceを実装
            // greet("太郎") → "こんにちは、太郎さん！"

            --- TODO 3: greeting-en モジュール ---

            // module-info.java
            // TODO: module-info.java を自分で書いてみる

            // greeting/en/EnglishGreeting.java
            // TODO: GreetingServiceを実装
            // greet("Taro") → "Hello, Taro!"

            --- TODO 4: app モジュール ---

            // module-info.java
            module app {
                requires greeting.api;
                uses greeting.api.GreetingService;
            }

            // app/Main.java
            // TODO: ServiceLoaderでGreetingServiceを取得して使う
            // import java.util.ServiceLoader;
            // ServiceLoader.load(GreetingService.class)
            //     .forEach(svc -> System.out.println(svc.greet("太郎")));

            --- ビルドと実行手順 ---

            # 1. コンパイル（各モジュールを順に）
            javac -d out/greeting-api \\
                greeting-api/src/module-info.java \\
                greeting-api/src/greeting/api/GreetingService.java

            javac --module-path out -d out/greeting-jp \\
                greeting-jp/src/module-info.java \\
                greeting-jp/src/greeting/jp/JapaneseGreeting.java

            javac --module-path out -d out/greeting-en \\
                greeting-en/src/module-info.java \\
                greeting-en/src/greeting/en/EnglishGreeting.java

            javac --module-path out -d out/app \\
                app/src/module-info.java \\
                app/src/app/Main.java

            # 2. 実行
            java --module-path out -m app/app.Main

            # 期待出力:
            # こんにちは、太郎さん！
            # Hello, 太郎!

            =====================================================
            ■ 追加チャレンジ
            =====================================================

            1. jlink でカスタムランタイムを作成してみる:
               jlink --module-path out:$JAVA_HOME/jmods \\
                      --add-modules app \\
                      --output custom-runtime
               ./custom-runtime/bin/java -m app/app.Main

            2. exports ... to で限定公開を試す

            3. opens を使ってリフレクションアクセスを許可する

            4. --illegal-access オプションの挙動を確認する
            """;
        System.out.println(instructions);
    }
}
