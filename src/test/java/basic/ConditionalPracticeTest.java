package basic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import basic.ConditionalPractice.Signal;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

class ConditionalPracticeTest {

    private String captureOutput(Runnable action) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(baos));
        try {
            action.run();
        } finally {
            System.setOut(original);
        }
        return baos.toString().trim();
    }

    // --- Q1: 成績判定 ---
    @Test
    @DisplayName("Q1: 成績判定 - A (90以上)")
    void testGradeA() {
        assertEquals("A", ConditionalPractice.gradeOf(95));
        assertEquals("A", ConditionalPractice.gradeOf(90));
    }

    @Test
    @DisplayName("Q1: 成績判定 - B (80以上)")
    void testGradeB() {
        assertEquals("B", ConditionalPractice.gradeOf(82));
        assertEquals("B", ConditionalPractice.gradeOf(80));
    }

    @Test
    @DisplayName("Q1: 成績判定 - C (60以上)")
    void testGradeC() {
        assertEquals("C", ConditionalPractice.gradeOf(65));
        assertEquals("C", ConditionalPractice.gradeOf(60));
    }

    @Test
    @DisplayName("Q1: 成績判定 - D (60未満)")
    void testGradeD() {
        assertEquals("D", ConditionalPractice.gradeOf(40));
        assertEquals("D", ConditionalPractice.gradeOf(0));
    }

    @Test
    @DisplayName("Q1: 成績判定 - Invalid (範囲外)")
    void testGradeInvalid() {
        assertEquals("Invalid", ConditionalPractice.gradeOf(150));
        assertEquals("Invalid", ConditionalPractice.gradeOf(-1));
    }

    // --- Q2: 曜日判定 ---
    @Test
    @DisplayName("Q2: 曜日判定")
    void testDayOfWeek() {
        assertEquals("月曜日", ConditionalPractice.dayOfWeek(1));
        assertEquals("火曜日", ConditionalPractice.dayOfWeek(2));
        assertEquals("水曜日", ConditionalPractice.dayOfWeek(3));
        assertEquals("木曜日", ConditionalPractice.dayOfWeek(4));
        assertEquals("金曜日", ConditionalPractice.dayOfWeek(5));
        assertEquals("土曜日", ConditionalPractice.dayOfWeek(6));
        assertEquals("日曜日", ConditionalPractice.dayOfWeek(7));
    }

    // --- Q3: switch式 ---
    @Test
    @DisplayName("Q3: 季節メッセージ")
    void testSeasonMessage() {
        assertEquals("桜の季節です", ConditionalPractice.seasonMessage("SPRING"));
        assertEquals("暑い夏です", ConditionalPractice.seasonMessage("SUMMER"));
        assertEquals("紅葉の季節です", ConditionalPractice.seasonMessage("AUTUMN"));
        assertEquals("雪の季節です", ConditionalPractice.seasonMessage("WINTER"));
    }

    // --- Q4: 三項演算子 ---
    @Test
    @DisplayName("Q4: 偶数/奇数判定")
    void testEvenOrOdd() {
        assertEquals("奇数", ConditionalPractice.evenOrOdd(5));
        assertEquals("偶数", ConditionalPractice.evenOrOdd(8));
        assertEquals("偶数", ConditionalPractice.evenOrOdd(0));
        assertEquals("奇数", ConditionalPractice.evenOrOdd(-3));
    }

    // --- Q5: うるう年 ---
    @Test
    @DisplayName("Q5: うるう年判定")
    void testIsLeapYear() {
        assertTrue(ConditionalPractice.isLeapYear(2024), "2024はうるう年");
        assertTrue(ConditionalPractice.isLeapYear(2000), "2000はうるう年 (400で割り切れる)");
        assertFalse(ConditionalPractice.isLeapYear(1900), "1900はうるう年ではない (100で割り切れるが400では割り切れない)");
        assertFalse(ConditionalPractice.isLeapYear(2023), "2023はうるう年ではない");
        assertTrue(ConditionalPractice.isLeapYear(2028), "2028はうるう年");
    }

    // --- Q6: instanceof パターンマッチング ---
    @Test
    @DisplayName("Q6: instanceofパターンマッチングで型に応じた出力")
    void testDescribeObject() {
        String strOutput = captureOutput(() -> ConditionalPractice.describeObject("Hello"));
        assertTrue(strOutput.contains("文字列"), "Stringの場合「文字列」を含むはず");
        assertTrue(strOutput.contains("5"), "Helloの長さ5を含むはず");

        String intOutput = captureOutput(() -> ConditionalPractice.describeObject(42));
        assertTrue(intOutput.contains("整数"), "Integerの場合「整数」を含むはず");
        assertTrue(intOutput.contains("true"), "42は偶数なのでtrueを含むはず");

        String listOutput = captureOutput(() ->
            ConditionalPractice.describeObject(Arrays.asList(1, 2, 3)));
        assertTrue(listOutput.contains("リスト"), "Listの場合「リスト」を含むはず");
        assertTrue(listOutput.contains("3"), "要素数3を含むはず");

        String otherOutput = captureOutput(() -> ConditionalPractice.describeObject(3.14));
        assertTrue(otherOutput.contains("その他"), "Doubleの場合「その他」を含むはず");
    }

    // --- Q7: Optional ---
    @Test
    @DisplayName("Q7a: null安全な大文字変換")
    void testSafeUpperCase() {
        assertEquals("HELLO", ConditionalPractice.safeUpperCase("hello"));
        assertEquals("(empty)", ConditionalPractice.safeUpperCase(null));
    }

    @Test
    @DisplayName("Q7b: 4文字以上の文字列を検索")
    void testFindFirstLong() {
        Optional<String> found = ConditionalPractice.findFirstLong(
            Arrays.asList("hi", "hello", "hey"));
        assertTrue(found.isPresent(), "4文字以上の文字列が見つかるはず");
        assertEquals("hello", found.get());

        Optional<String> notFound = ConditionalPractice.findFirstLong(
            Arrays.asList("hi", "hey"));
        assertTrue(notFound.isEmpty(), "4文字以上の文字列がないのでemptyのはず");
    }

    // --- Q8: enum + switch ---
    @Test
    @DisplayName("Q8: 信号機の動作指示")
    void testTrafficAction() {
        assertEquals("停止してください", ConditionalPractice.trafficAction(Signal.RED));
        assertEquals("進んでください", ConditionalPractice.trafficAction(Signal.GREEN));
        assertEquals("注意して進んでください", ConditionalPractice.trafficAction(Signal.YELLOW));
    }

    // --- Q9: BMI判定 ---
    @Test
    @DisplayName("Q9: BMIカテゴリ判定")
    void testBmiCategory() {
        assertEquals("低体重", ConditionalPractice.bmiCategory(17.0));
        assertEquals("普通体重", ConditionalPractice.bmiCategory(22.0));
        assertEquals("肥満(1度)", ConditionalPractice.bmiCategory(27.0));
        assertEquals("肥満(2度)", ConditionalPractice.bmiCategory(33.0));
        assertEquals("肥満(3度)", ConditionalPractice.bmiCategory(38.0));
    }

    // --- Q10: ガード節 ---
    @Test
    @DisplayName("Q10: 年齢バリデーション（ガード節）")
    void testValidateAge() {
        assertEquals("エラー: 負の値です", ConditionalPractice.validateAge(-1));
        assertEquals("エラー: 現実的な年齢ではありません", ConditionalPractice.validateAge(200));
        assertEquals("未成年です", ConditionalPractice.validateAge(17));
        assertEquals("成人です", ConditionalPractice.validateAge(25));
        assertEquals("成人です", ConditionalPractice.validateAge(18));
    }
}
