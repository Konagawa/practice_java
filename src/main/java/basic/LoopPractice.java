package basic;

import java.util.Arrays;
import java.util.List;

/**
 * ループ処理の練習
 * 各メソッドのTODO部分を実装してください。
 * mainメソッドを実行して結果を確認しましょう。
 */
public class LoopPractice {

    public static void main(String[] args) {
        System.out.println("=== Q1: 1～10の合計 ===");
        System.out.println("結果: " + sumOneToTen());
        System.out.println("期待値: 55");

        System.out.println("\n=== Q2: FizzBuzz ===");
        fizzBuzz(20);

        System.out.println("\n=== Q3: 九九の表 ===");
        multiplicationTable();

        System.out.println("\n=== Q4: 配列の逆順出力 ===");
        int[] nums = {10, 20, 30, 40, 50};
        printReverse(nums);
        System.out.println("期待値: 50 40 30 20 10");

        System.out.println("\n=== Q5: 素数判定 ===");
        System.out.println("7は素数? " + isPrime(7) + " (期待値: true)");
        System.out.println("12は素数? " + isPrime(12) + " (期待値: false)");
        System.out.println("2は素数? " + isPrime(2) + " (期待値: true)");

        System.out.println("\n=== Q6: while で桁数カウント ===");
        System.out.println("12345の桁数: " + countDigits(12345) + " (期待値: 5)");
        System.out.println("0の桁数: " + countDigits(0) + " (期待値: 1)");

        System.out.println("\n=== Q7: do-while でユーザ入力シミュレーション ===");
        simulateRetry();

        System.out.println("\n=== Q8: 拡張for文でListを処理 ===");
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry", "Date");
        printWithIndex(fruits);

        System.out.println("\n=== Q9: ネストループで三角形 ===");
        printTriangle(5);
        // 期待値:
        // *
        // **
        // ***
        // ****
        // *****

        System.out.println("\n=== Q10: ラベル付きbreak ===");
        findPairWithSum(new int[]{1, 5, 3, 7, 2, 8}, 10);
        // 合計が10になるペアを1つ見つけたら終了
    }

    // Q1: forループで1～10の合計を返す
    public static int sumOneToTen() {
        // TODO: forループを使って1～10の合計を計算して返す
        return 0;
    }

    // Q2: 1～nまでのFizzBuzz
    // 3の倍数→"Fizz", 5の倍数→"Buzz", 両方→"FizzBuzz", それ以外→数字
    public static void fizzBuzz(int n) {
        // TODO: forループでFizzBuzzを実装
    }

    // Q3: 九九の表を出力（1x1=1 ～ 9x9=81）
    public static void multiplicationTable() {
        // TODO: 二重forループで九九の表を出力
        // ヒント: System.out.printf("%4d", result) で桁を揃えられる
    }

    // Q4: 配列を逆順に出力（スペース区切り）
    public static void printReverse(int[] nums) {
        // TODO: forループで配列を末尾から出力
    }

    // Q5: nが素数かどうか判定する
    public static boolean isPrime(int n) {
        // TODO: 2未満はfalse、2以上はforループで割り切れるか判定
        // ヒント: Math.sqrt(n)まで調べれば十分
        return false;
    }

    // Q6: whileループで桁数をカウントする
    public static int countDigits(int n) {
        // TODO: whileループで10で割り続けて桁数を返す
        // 注意: n=0の場合は1を返す
        return 0;
    }

    // Q7: do-whileで「リトライ処理」をシミュレーション
    // 1～6のランダムな数を生成し、6が出るまで繰り返す
    public static void simulateRetry() {
        // TODO: do-while を使って実装
        // ヒント: (int)(Math.random() * 6) + 1 で1～6のランダム値
        // 各試行で「試行N回目: 値=X」と出力し、6が出たら「成功!」と出力
    }

    // Q8: 拡張for文でインデックス付き出力
    // 例: "[0] Apple", "[1] Banana" ...
    public static void printWithIndex(List<String> items) {
        // TODO: 拡張for文を使いつつインデックスも管理して出力
        // ヒント: カウンタ変数を別途用意する
    }

    // Q9: ネストループで右三角形を出力
    public static void printTriangle(int height) {
        // TODO: 外側ループで行、内側ループで"*"を出力
    }

    // Q10: ラベル付きbreakで二重ループを脱出
    // 配列から合計がtargetになるペアを見つけて出力
    public static void findPairWithSum(int[] arr, int target) {
        // TODO: ラベル付きbreakを使って二重ループから脱出
        // 見つけたら「ペア発見: arr[i] + arr[j] = target」と出力
    }
}
