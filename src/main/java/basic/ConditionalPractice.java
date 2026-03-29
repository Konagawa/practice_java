package basic;

import java.util.List;
import java.util.Arrays;
import java.util.Optional;

/**
 * 条件分岐・判定処理の練習
 * 各メソッドのTODO部分を実装してください。
 */
public class ConditionalPractice {

    public static void main(String[] args) {
        System.out.println("=== Q1: 成績判定 ===");
        System.out.println("95 → " + gradeOf(95) + " (期待値: A)");
        System.out.println("82 → " + gradeOf(82) + " (期待値: B)");
        System.out.println("65 → " + gradeOf(65) + " (期待値: C)");
        System.out.println("40 → " + gradeOf(40) + " (期待値: D)");
        System.out.println("150 → " + gradeOf(150) + " (期待値: Invalid)");

        System.out.println("\n=== Q2: switchで曜日判定 ===");
        System.out.println("1 → " + dayOfWeek(1) + " (期待値: 月曜日)");
        System.out.println("5 → " + dayOfWeek(5) + " (期待値: 金曜日)");
        System.out.println("7 → " + dayOfWeek(7) + " (期待値: 日曜日)");

        System.out.println("\n=== Q3: switch式 (Java 14+) ===");
        System.out.println("SPRING → " + seasonMessage("SPRING") + " (期待値: 桜の季節です)");
        System.out.println("SUMMER → " + seasonMessage("SUMMER") + " (期待値: 暑い夏です)");

        System.out.println("\n=== Q4: 三項演算子 ===");
        System.out.println("5 → " + evenOrOdd(5) + " (期待値: 奇数)");
        System.out.println("8 → " + evenOrOdd(8) + " (期待値: 偶数)");

        System.out.println("\n=== Q5: 複合条件 ===");
        System.out.println("うるう年判定 2024: " + isLeapYear(2024) + " (期待値: true)");
        System.out.println("うるう年判定 1900: " + isLeapYear(1900) + " (期待値: false)");
        System.out.println("うるう年判定 2000: " + isLeapYear(2000) + " (期待値: true)");

        System.out.println("\n=== Q6: instanceof パターンマッチング (Java 16+) ===");
        describeObject("Hello");
        describeObject(42);
        describeObject(Arrays.asList(1, 2, 3));
        describeObject(3.14);

        System.out.println("\n=== Q7: nullチェックとOptional ===");
        System.out.println(safeUpperCase("hello") + " (期待値: HELLO)");
        System.out.println(safeUpperCase(null) + " (期待値: (empty))");
        System.out.println(findFirstLong(Arrays.asList("hi", "hello", "hey")) + " (期待値: Optional[hello])");
        System.out.println(findFirstLong(Arrays.asList("hi", "hey")) + " (期待値: Optional.empty)");

        System.out.println("\n=== Q8: enum + switch ===");
        System.out.println(trafficAction(Signal.RED) + " (期待値: 停止してください)");
        System.out.println(trafficAction(Signal.GREEN) + " (期待値: 進んでください)");
        System.out.println(trafficAction(Signal.YELLOW) + " (期待値: 注意して進んでください)");

        System.out.println("\n=== Q9: 複雑な条件分岐 - BMI判定 ===");
        System.out.println("BMI 17.0 → " + bmiCategory(17.0) + " (期待値: 低体重)");
        System.out.println("BMI 22.0 → " + bmiCategory(22.0) + " (期待値: 普通体重)");
        System.out.println("BMI 27.0 → " + bmiCategory(27.0) + " (期待値: 肥満(1度))");

        System.out.println("\n=== Q10: ガード節（早期リターン） ===");
        System.out.println(validateAge(-1));   // 期待値: エラー: 負の値です
        System.out.println(validateAge(200));   // 期待値: エラー: 現実的な年齢ではありません
        System.out.println(validateAge(17));    // 期待値: 未成年です
        System.out.println(validateAge(25));    // 期待値: 成人です
    }

    enum Signal { RED, GREEN, YELLOW }

    // Q1: 点数(0～100)から成績を返す
    // 90以上→A, 80以上→B, 60以上→C, それ以外→D, 範囲外→Invalid
    public static String gradeOf(int score) {
        // TODO: if-else ifチェーンで実装

        if (score > 100) return "Invalid";
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 60) return "C";
        return "D";
    }

    // Q2: 1～7の数値を曜日文字列に変換 (1=月曜日, 7=日曜日)
    public static String dayOfWeek(int day) {
        // TODO: switch文で実装
        return "";
    }

    // Q3: 季節名から季節の説明を返す（switch式を使う）
    // SPRING→桜の季節です, SUMMER→暑い夏です, AUTUMN→紅葉の季節です, WINTER→雪の季節です
    public static String seasonMessage(String season) {
        // TODO: switch式 (-> 構文) を使って実装
        // ヒント: return switch (season) { case "SPRING" -> "..."; ... default -> "..."; };
        return "";
    }

    // Q4: 三項演算子で偶数/奇数を判定
    public static String evenOrOdd(int n) {
        // TODO: 三項演算子で1行で実装
        return "";
    }

    // Q5: うるう年判定
    // 4で割り切れる かつ (100で割り切れない または 400で割り切れる)
    public static boolean isLeapYear(int year) {
        // TODO: 複合条件で実装
        return false;
    }

    // Q6: instanceofパターンマッチングでオブジェクトの種類を表示
    public static void describeObject(Object obj) {
        // TODO: if (obj instanceof String s) のパターンマッチング構文を使う
        // String → "文字列: (値), 長さ: (長さ)"
        // Integer → "整数: (値), 偶数? (true/false)"
        // List → "リスト: 要素数 (サイズ)"
        // その他 → "その他: (クラス名)"
    }

    // Q7a: null安全な大文字変換（Optionalを使う）
    public static String safeUpperCase(String input) {
        // TODO: Optional.ofNullable を使って実装
        // nullの場合は "(empty)" を返す
        return "";
    }

    // Q7b: リストから最初の4文字以上の文字列を返す
    public static Optional<String> findFirstLong(List<String> words) {
        // TODO: ループとOptionalで実装（streamは使わない）
        return Optional.empty();
    }

    // Q8: enumとswitchを組み合わせた信号機の動作指示
    public static String trafficAction(Signal signal) {
        // TODO: switch文またはswitch式で実装
        return "";
    }

    // Q9: BMI値からカテゴリを返す
    // 18.5未満→低体重, 25未満→普通体重, 30未満→肥満(1度), 35未満→肥満(2度), 35以上→肥満(3度)
    public static String bmiCategory(double bmi) {
        // TODO: if-else ifで実装
        return "";
    }

    // Q10: ガード節パターンで年齢バリデーション
    public static String validateAge(int age) {
        // TODO: 早期リターン（ガード節）を使って見通しよく実装
        // 負の値 → "エラー: 負の値です"
        // 150以上 → "エラー: 現実的な年齢ではありません"
        // 18未満 → "未成年です"
        // それ以外 → "成人です"
        return "";
    }
}
