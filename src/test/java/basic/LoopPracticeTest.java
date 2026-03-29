package basic;

/*
 * ============================================================
 *  JUnit 5 入門ガイド （初めてのテストコード）
 * ============================================================
 *
 *  ■ JUnit とは？
 *    Java のユニットテスト（単体テスト）フレームワーク。
 *    メソッドの戻り値や動作が正しいかを「自動で」検証できる。
 *
 *  ■ テストの書き方（3ステップ）
 *    1. @Test アノテーションをメソッドに付ける → JUnitが「これはテストだ」と認識する
 *    2. テスト対象メソッドを呼び出す
 *    3. assertEquals(期待値, 実際の値) などで検証する（= アサーション）
 *
 *  ■ 主なアサーション（検証メソッド）
 *    assertEquals(expected, actual)    : 値が等しいか
 *    assertNotEquals(unexpected, actual): 値が等しくないか
 *    assertTrue(condition)             : 条件が true か
 *    assertFalse(condition)            : 条件が false か
 *    assertNull(object)                : null か
 *    assertNotNull(object)             : null でないか
 *    assertThrows(Exception.class, () -> ...) : 例外が発生するか
 *
 *  ■ アノテーション一覧
 *    @Test           : テストメソッドを示す
 *    @DisplayName    : テスト名を日本語等で表示する
 *    @BeforeEach     : 各テストの前に実行される（初期化処理に使う）
 *    @AfterEach      : 各テストの後に実行される（後片付けに使う）
 *    @BeforeAll      : 全テストの前に1回だけ実行（static メソッド）
 *    @Disabled       : テストを一時的にスキップする
 *
 *  ■ テストの実行方法
 *    ./mvnw test                              : 全テスト実行
 *    ./mvnw test -Dtest=LoopPracticeTest      : このファイルだけ実行
 *    ./mvnw test -Dtest="basic.*"             : basicパッケージだけ実行
 *
 *  ■ テスト結果の見方
 *    Tests run: 10, Failures: 3, Errors: 0, Skipped: 0
 *      → 10個中3個が失敗（= まだTODOが3個残っている）
 *    BUILD SUCCESS → 全テスト通過！
 * ============================================================
 */

// JUnit 5 のインポート
import org.junit.jupiter.api.Test;            // テストメソッドに付けるアノテーション
import org.junit.jupiter.api.DisplayName;     // テスト名を日本語で表示
import static org.junit.jupiter.api.Assertions.*;  // assertEquals 等の検証メソッド

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

/**
 * LoopPractice のテストクラス
 *
 * 命名規則: テスト対象クラス名 + "Test" がJUnitの慣例。
 * LoopPractice → LoopPracticeTest
 */
class LoopPracticeTest {

    // ===========================================
    // ヘルパーメソッド: System.out の出力をキャプチャする
    // テスト内で printReverse() のような出力系メソッドの結果を検証するために使う
    // ===========================================
    private String captureOutput(Runnable action) {
        // System.out を一時的に差し替えて、出力を文字列として取得する技法
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream original = System.out;          // 元のSystem.outを退避
        System.setOut(new PrintStream(baos));        // 出力先を差し替え
        try {
            action.run();                            // テスト対象を実行
        } finally {
            System.setOut(original);                 // 必ず元に戻す（finallyで保証）
        }
        return baos.toString().trim();
    }

    // ===========================================
    // Q1: 1～10の合計
    // ===========================================
    @Test                                           // ← これが「テストメソッド」の目印
    @DisplayName("Q1: forループで1～10の合計が55になる")  // ← テスト結果に表示される名前
    void testSumOneToTen() {
        // assertEquals(期待値, 実際の値) で検証
        // テスト対象: LoopPractice.sumOneToTen()
        assertEquals(55, LoopPractice.sumOneToTen());
    }

    // ===========================================
    // Q2: FizzBuzz
    // ===========================================
    @Test
    @DisplayName("Q2: FizzBuzzが正しく出力される")
    void testFizzBuzz() {
        String output = captureOutput(() -> LoopPractice.fizzBuzz(15));

        // assertTrue(条件) : 条件が true であることを検証
        assertTrue(output.contains("FizzBuzz"),
                "15はFizzBuzzのはず（3と5の公倍数）");
        assertTrue(output.contains("Fizz"),
                "3の倍数でFizzが出力されるはず");
        assertTrue(output.contains("Buzz"),
                "5の倍数でBuzzが出力されるはず");

        // 各行をチェック: "1"で始まり、"FizzBuzz"で終わるはず
        String[] lines = output.split("\\r?\\n");
        assertEquals("1", lines[0].trim(), "1行目は1");
        assertEquals("2", lines[1].trim(), "2行目は2");
        assertEquals("Fizz", lines[2].trim(), "3行目はFizz");
        assertEquals("FizzBuzz", lines[14].trim(), "15行目はFizzBuzz");
    }

    // ===========================================
    // Q3: 九九の表
    // ===========================================
    @Test
    @DisplayName("Q3: 九九の表に正しい値が含まれる")
    void testMultiplicationTable() {
        String output = captureOutput(() -> LoopPractice.multiplicationTable());

        // 出力に特定の値が含まれることを確認
        assertTrue(output.contains("1"), "1x1=1が含まれるはず");
        assertTrue(output.contains("81"), "9x9=81が含まれるはず");
        assertTrue(output.contains("72"), "8x9=72が含まれるはず");
    }

    // ===========================================
    // Q4: 配列の逆順出力
    // ===========================================
    @Test
    @DisplayName("Q4: 配列を逆順で出力する")
    void testPrintReverse() {
        String output = captureOutput(() ->
            LoopPractice.printReverse(new int[]{10, 20, 30, 40, 50})
        );
        assertEquals("50 40 30 20 10", output);
    }

    // ===========================================
    // Q5: 素数判定
    // ===========================================
    @Test
    @DisplayName("Q5: 素数判定が正しく動作する")
    void testIsPrime() {
        // assertTrue / assertFalse で真偽値を検証
        assertTrue(LoopPractice.isPrime(2), "2は素数");
        assertTrue(LoopPractice.isPrime(3), "3は素数");
        assertTrue(LoopPractice.isPrime(7), "7は素数");
        assertTrue(LoopPractice.isPrime(97), "97は素数");
        assertFalse(LoopPractice.isPrime(1), "1は素数ではない");
        assertFalse(LoopPractice.isPrime(4), "4は素数ではない");
        assertFalse(LoopPractice.isPrime(12), "12は素数ではない");
        assertFalse(LoopPractice.isPrime(100), "100は素数ではない");
    }

    // ===========================================
    // Q6: 桁数カウント
    // ===========================================
    @Test
    @DisplayName("Q6: whileループで桁数を正しくカウントする")
    void testCountDigits() {
        assertEquals(1, LoopPractice.countDigits(0), "0は1桁");
        assertEquals(1, LoopPractice.countDigits(5), "5は1桁");
        assertEquals(3, LoopPractice.countDigits(100), "100は3桁");
        assertEquals(5, LoopPractice.countDigits(12345), "12345は5桁");
        assertEquals(7, LoopPractice.countDigits(9999999), "9999999は7桁");
    }

    // ===========================================
    // Q7: do-whileリトライ（ランダム要素あり → 実行されることだけ確認）
    // ===========================================
    @Test
    @DisplayName("Q7: do-whileリトライが実行され、成功!で終わる")
    void testSimulateRetry() {
        String output = captureOutput(() -> LoopPractice.simulateRetry());

        // ランダム値なので正確な出力は不明だが、以下は必ず成立するはず
        assertTrue(output.contains("試行"), "「試行」という文字が出力されるはず");
        assertTrue(output.contains("成功"), "最終的に「成功」が出力されるはず");
    }

    // ===========================================
    // Q8: 拡張for文 + インデックス
    // ===========================================
    @Test
    @DisplayName("Q8: 拡張for文でインデックス付き出力される")
    void testPrintWithIndex() {
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry");
        String output = captureOutput(() -> LoopPractice.printWithIndex(fruits));

        assertTrue(output.contains("[0] Apple"), "[0] Appleが含まれるはず");
        assertTrue(output.contains("[1] Banana"), "[1] Bananaが含まれるはず");
        assertTrue(output.contains("[2] Cherry"), "[2] Cherryが含まれるはず");
    }

    // ===========================================
    // Q9: 三角形出力
    // ===========================================
    @Test
    @DisplayName("Q9: ネストループで三角形が出力される")
    void testPrintTriangle() {
        String output = captureOutput(() -> LoopPractice.printTriangle(5));
        String[] lines = output.split("\\r?\\n");

        assertEquals(5, lines.length, "5行出力されるはず");
        assertEquals("*", lines[0].trim(), "1行目は*");
        assertEquals("**", lines[1].trim(), "2行目は**");
        assertEquals("*****", lines[4].trim(), "5行目は*****");
    }

    // ===========================================
    // Q10: ラベル付きbreak
    // ===========================================
    @Test
    @DisplayName("Q10: ラベル付きbreakでペアを発見する")
    void testFindPairWithSum() {
        String output = captureOutput(() ->
            LoopPractice.findPairWithSum(new int[]{1, 5, 3, 7, 2, 8}, 10)
        );

        // "ペア発見" が出力され、合計が10になるペアが見つかるはず
        assertTrue(output.contains("ペア発見"), "「ペア発見」が出力されるはず");
        assertTrue(output.contains("10"), "合計10が出力に含まれるはず");
    }
}
