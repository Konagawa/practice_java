package advanced;

import java.util.*;
import java.util.stream.*;

/**
 * Stream API の練習
 * Java 8+ の Stream を使いこなす練習問題です。
 * 各メソッドのTODO部分を実装してください。
 */
public class StreamPractice {

    record Employee(String name, String department, int age, double salary) {}

    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee("田中", "開発", 28, 450000),
            new Employee("佐藤", "営業", 35, 520000),
            new Employee("鈴木", "開発", 42, 680000),
            new Employee("高橋", "人事", 31, 480000),
            new Employee("伊藤", "開発", 26, 420000),
            new Employee("渡辺", "営業", 45, 600000),
            new Employee("山本", "人事", 29, 440000),
            new Employee("中村", "開発", 38, 620000)
        );

        System.out.println("=== Q1: filter - 開発部のメンバー ===");
        System.out.println(filterByDepartment(employees, "開発"));
        // 期待値: [田中, 鈴木, 伊藤, 中村]

        System.out.println("\n=== Q2: map - 全員の名前リスト ===");
        System.out.println(getAllNames(employees));
        // 期待値: [田中, 佐藤, 鈴木, 高橋, 伊藤, 渡辺, 山本, 中村]

        System.out.println("\n=== Q3: sorted - 年齢順 ===");
        System.out.println(sortByAge(employees));

        System.out.println("\n=== Q4: reduce - 給与合計 ===");
        System.out.println("給与合計: " + totalSalary(employees));

        System.out.println("\n=== Q5: collect + groupingBy - 部署別グループ ===");
        System.out.println(groupByDepartment(employees));

        System.out.println("\n=== Q6: flatMap ===");
        List<List<Integer>> nested = List.of(
            List.of(1, 2, 3),
            List.of(4, 5),
            List.of(6, 7, 8, 9)
        );
        System.out.println("平坦化: " + flatten(nested));
        // 期待値: [1, 2, 3, 4, 5, 6, 7, 8, 9]

        System.out.println("\n=== Q7: 統計 - 部署別平均給与 ===");
        System.out.println(averageSalaryByDepartment(employees));

        System.out.println("\n=== Q8: チェーン処理 ===");
        System.out.println("30歳以上の開発部員の名前(給与降順): "
            + seniorDevelopers(employees));
        // 期待値: [鈴木, 中村]

        System.out.println("\n=== Q9: Optional と Stream ===");
        System.out.println("最高給与者: " + highestPaid(employees));
        System.out.println("空リスト: " + highestPaid(List.of()));

        System.out.println("\n=== Q10: toMap でマップ作成 ===");
        System.out.println(nameToSalaryMap(employees));

        System.out.println("\n=== Q11: partitioningBy ===");
        System.out.println(partitionBySalary(employees, 500000));
        // 50万以上 / 未満 で分割

        System.out.println("\n=== Q12: 自作Collectorと集約 ===");
        System.out.println("カンマ区切り名前: " + joinNames(employees));
        // 期待値: 田中, 佐藤, 鈴木, 高橋, 伊藤, 渡辺, 山本, 中村

        System.out.println("\n=== Q13: IntStream / rangeClosed ===");
        System.out.println("1～100の偶数の合計: " + sumEvenNumbers());
        // 期待値: 2550

        System.out.println("\n=== Q14: distinct + count ===");
        List<String> words = List.of("apple", "banana", "apple", "cherry", "banana", "date");
        System.out.println("ユニーク単語数: " + countDistinct(words));
        // 期待値: 4

        System.out.println("\n=== Q15: peek でデバッグ ===");
        debugStream();
    }

    // Q1: 指定部署に所属する社員の名前リストを返す
    public static List<String> filterByDepartment(List<Employee> employees, String dept) {
        // TODO: filter + map + collect
        return List.of();
    }

    // Q2: 全社員の名前リストを返す
    public static List<String> getAllNames(List<Employee> employees) {
        // TODO: map + collect
        return List.of();
    }

    // Q3: 年齢昇順でソートした名前リストを返す
    public static List<String> sortByAge(List<Employee> employees) {
        // TODO: sorted + Comparator + map + collect
        return List.of();
    }

    // Q4: 全社員の給与合計を返す
    public static double totalSalary(List<Employee> employees) {
        // TODO: mapToDouble + sum もしくは reduce を使用
        return 0;
    }

    // Q5: 部署名をキー、社員名リストを値とするMapを返す
    public static Map<String, List<String>> groupByDepartment(List<Employee> employees) {
        // TODO: Collectors.groupingBy + Collectors.mapping
        return Map.of();
    }

    // Q6: ネストされたリストを平坦化する
    public static List<Integer> flatten(List<List<Integer>> nested) {
        // TODO: flatMap + collect
        return List.of();
    }

    // Q7: 部署別の平均給与をMapで返す
    public static Map<String, Double> averageSalaryByDepartment(List<Employee> employees) {
        // TODO: groupingBy + Collectors.averagingDouble
        return Map.of();
    }

    // Q8: 30歳以上の開発部社員の名前を給与降順で返す
    public static List<String> seniorDevelopers(List<Employee> employees) {
        // TODO: 複数のStream操作をチェーンして実装
        return List.of();
    }

    // Q9: 最高給与の社員名をOptionalで返す
    public static Optional<String> highestPaid(List<Employee> employees) {
        // TODO: max + map で Optional<String> を返す
        return Optional.empty();
    }

    // Q10: 名前→給与のMapを作成
    public static Map<String, Double> nameToSalaryMap(List<Employee> employees) {
        // TODO: Collectors.toMap
        return Map.of();
    }

    // Q11: 給与が閾値以上/未満で2グループに分割
    public static Map<Boolean, List<String>> partitionBySalary(List<Employee> employees, double threshold) {
        // TODO: Collectors.partitioningBy + mapping
        return Map.of();
    }

    // Q12: 全社員の名前をカンマ区切りの文字列にする
    public static String joinNames(List<Employee> employees) {
        // TODO: Collectors.joining
        return "";
    }

    // Q13: IntStreamで1～100の偶数の合計を返す
    public static int sumEvenNumbers() {
        // TODO: IntStream.rangeClosed + filter + sum
        return 0;
    }

    // Q14: リスト内のユニークな要素数を返す
    public static long countDistinct(List<String> words) {
        // TODO: distinct + count
        return 0;
    }

    // Q15: peekを使ってStream処理の中間状態をデバッグ出力
    public static void debugStream() {
        // TODO: 1～10の数値をStreamで処理
        // peek で各ステップを出力しながら:
        //   1. 偶数のみフィルタ
        //   2. 2倍にする
        //   3. リストに集約
        // 例: "フィルタ後: 2", "変換後: 4" のように出力
    }
}
