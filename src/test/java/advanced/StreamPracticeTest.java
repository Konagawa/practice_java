package advanced;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import advanced.StreamPractice.Employee;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.*;

/**
 * StreamPractice のテストクラス
 *
 * ■ 新しいJUnit機能の紹介
 *   @BeforeAll : 全テストの前に1回だけ実行（テストデータの準備に使う）
 *                static メソッドでなければならない
 */
class StreamPracticeTest {

    // 全テストで共有するテストデータ
    // @BeforeAll で初期化する
    static List<Employee> employees;

    /**
     * @BeforeAll: テストクラス内の全テストが実行される前に1回だけ呼ばれる。
     * テストデータの準備など、重い初期化処理に使う。
     */
    @BeforeAll
    static void setUp() {
        employees = List.of(
            new Employee("田中", "開発", 28, 450000),
            new Employee("佐藤", "営業", 35, 520000),
            new Employee("鈴木", "開発", 42, 680000),
            new Employee("高橋", "人事", 31, 480000),
            new Employee("伊藤", "開発", 26, 420000),
            new Employee("渡辺", "営業", 45, 600000),
            new Employee("山本", "人事", 29, 440000),
            new Employee("中村", "開発", 38, 620000)
        );
    }

    @Test
    @DisplayName("Q1: filter - 開発部のメンバー")
    void testFilterByDepartment() {
        List<String> devMembers = StreamPractice.filterByDepartment(employees, "開発");
        assertEquals(List.of("田中", "鈴木", "伊藤", "中村"), devMembers);
    }

    @Test
    @DisplayName("Q2: map - 全員の名前リスト")
    void testGetAllNames() {
        List<String> names = StreamPractice.getAllNames(employees);
        assertEquals(8, names.size());
        assertEquals("田中", names.get(0));
        assertEquals("中村", names.get(7));
    }

    @Test
    @DisplayName("Q3: sorted - 年齢昇順")
    void testSortByAge() {
        List<String> sorted = StreamPractice.sortByAge(employees);
        assertEquals("伊藤", sorted.get(0), "最年少は伊藤(26)");
        assertEquals("渡辺", sorted.get(sorted.size() - 1), "最年長は渡辺(45)");
    }

    @Test
    @DisplayName("Q4: reduce - 給与合計")
    void testTotalSalary() {
        double total = StreamPractice.totalSalary(employees);
        assertEquals(4210000.0, total, 0.01);
        // 第3引数の 0.01 は「許容誤差」: double比較は浮動小数点の誤差があるため
    }

    @Test
    @DisplayName("Q5: groupingBy - 部署別グループ")
    void testGroupByDepartment() {
        Map<String, List<String>> grouped = StreamPractice.groupByDepartment(employees);
        assertEquals(3, grouped.size(), "3部署あるはず");
        assertEquals(4, grouped.get("開発").size(), "開発部は4人");
        assertEquals(2, grouped.get("営業").size(), "営業部は2人");
        assertEquals(2, grouped.get("人事").size(), "人事部は2人");
    }

    @Test
    @DisplayName("Q6: flatMap - リストの平坦化")
    void testFlatten() {
        List<List<Integer>> nested = List.of(
            List.of(1, 2, 3),
            List.of(4, 5),
            List.of(6, 7, 8, 9)
        );
        assertEquals(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9), StreamPractice.flatten(nested));
    }

    @Test
    @DisplayName("Q7: 部署別平均給与")
    void testAverageSalaryByDepartment() {
        Map<String, Double> avg = StreamPractice.averageSalaryByDepartment(employees);
        assertEquals(542500.0, avg.get("開発"), 0.01, "開発部の平均給与");
        assertEquals(560000.0, avg.get("営業"), 0.01, "営業部の平均給与");
        assertEquals(460000.0, avg.get("人事"), 0.01, "人事部の平均給与");
    }

    @Test
    @DisplayName("Q8: チェーン - 30歳以上の開発部員(給与降順)")
    void testSeniorDevelopers() {
        List<String> result = StreamPractice.seniorDevelopers(employees);
        assertEquals(List.of("鈴木", "中村"), result);
    }

    @Test
    @DisplayName("Q9: Optional - 最高給与者")
    void testHighestPaid() {
        Optional<String> highest = StreamPractice.highestPaid(employees);
        assertTrue(highest.isPresent());
        assertEquals("鈴木", highest.get());

        Optional<String> empty = StreamPractice.highestPaid(List.of());
        assertTrue(empty.isEmpty(), "空リストの場合はOptional.empty");
    }

    @Test
    @DisplayName("Q10: toMap - 名前→給与マップ")
    void testNameToSalaryMap() {
        Map<String, Double> map = StreamPractice.nameToSalaryMap(employees);
        assertEquals(8, map.size());
        assertEquals(450000.0, map.get("田中"), 0.01);
        assertEquals(680000.0, map.get("鈴木"), 0.01);
    }

    @Test
    @DisplayName("Q11: partitioningBy - 給与で2分割")
    void testPartitionBySalary() {
        Map<Boolean, List<String>> partitioned = StreamPractice.partitionBySalary(employees, 500000);
        // true = 50万以上
        assertTrue(partitioned.get(true).contains("佐藤"));
        assertTrue(partitioned.get(true).contains("鈴木"));
        assertTrue(partitioned.get(true).contains("渡辺"));
        assertTrue(partitioned.get(true).contains("中村"));
        // false = 50万未満
        assertTrue(partitioned.get(false).contains("田中"));
        assertTrue(partitioned.get(false).contains("伊藤"));
    }

    @Test
    @DisplayName("Q12: joining - カンマ区切り")
    void testJoinNames() {
        String result = StreamPractice.joinNames(employees);
        assertEquals("田中, 佐藤, 鈴木, 高橋, 伊藤, 渡辺, 山本, 中村", result);
    }

    @Test
    @DisplayName("Q13: IntStream - 1～100の偶数の合計")
    void testSumEvenNumbers() {
        assertEquals(2550, StreamPractice.sumEvenNumbers());
    }

    @Test
    @DisplayName("Q14: distinct + count")
    void testCountDistinct() {
        List<String> words = List.of("apple", "banana", "apple", "cherry", "banana", "date");
        assertEquals(4, StreamPractice.countDistinct(words));
    }

    @Test
    @DisplayName("Q15: peek - デバッグ出力が実行される")
    void testDebugStream() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(baos));
        try {
            StreamPractice.debugStream();
        } finally {
            System.setOut(original);
        }
        String output = baos.toString();
        // 何かしら出力されていればOK（peekが動作している証拠）
        assertFalse(output.isEmpty(), "peekによるデバッグ出力があるはず");
    }
}
