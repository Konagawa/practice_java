package advanced;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.*;
import java.util.List;

/**
 * JdbcPractice のテストクラス
 *
 * ■ 新しいJUnit機能の紹介
 *   @TestMethodOrder  : テストの実行順序を制御する。
 *                       通常JUnitはテスト順序を保証しないが、
 *                       DBテストのようにCREATE→INSERT→SELECT の順序が必要な場合に使う。
 *   @Order(n)         : 実行順序を番号で指定（小さい順に実行）。
 *   @BeforeAll/@AfterAll : DB接続の初期化/後片付けに使う。
 *
 *   ■ assertDoesNotThrow の紹介
 *     assertDoesNotThrow(() -> someMethod())
 *     → メソッドが例外を投げないことを検証する。
 *     DB操作が正常に完了するかを確認するのに便利。
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)  // @Orderの番号順に実行
class JdbcPracticeTest {

    // テスト用のDB接続情報（JdbcPracticeと同じインメモリDB）
    private static final String URL = "jdbc:h2:mem:practice;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    // --- Q1: 接続テスト ---
    @Test
    @Order(1)
    @DisplayName("Q1: データベースに接続できる")
    void testConnect() {
        assertDoesNotThrow(
            () -> JdbcPractice.q1_connect(),
            "DB接続が例外なしで完了するはず"
        );
    }

    // --- Q2: テーブル作成 ---
    @Test
    @Order(2)
    @DisplayName("Q2: productsテーブルを作成できる")
    void testCreateTable() throws SQLException {
        assertDoesNotThrow(() -> JdbcPractice.q2_createTable());

        // テーブルが存在するか確認
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            DatabaseMetaData meta = conn.getMetaData();
            ResultSet rs = meta.getTables(null, null, "PRODUCTS", null);
            assertTrue(rs.next(), "PRODUCTSテーブルが存在するはず");
        }
    }

    // --- Q3: データ挿入 ---
    @Test
    @Order(3)
    @DisplayName("Q3: 5件のデータを挿入できる")
    void testInsert() throws SQLException {
        assertDoesNotThrow(() -> JdbcPractice.q3_insert());

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM products")) {
            rs.next();
            assertEquals(5, rs.getInt(1), "5件のデータが挿入されるはず");
        }
    }

    // --- Q4: 全データ取得 ---
    @Test
    @Order(4)
    @DisplayName("Q4: 全商品を取得できる")
    void testSelectAll() throws SQLException {
        List<JdbcPractice.Product> products = JdbcPractice.q4_selectAll();

        assertNotNull(products, "結果がnullでないはず");
        assertEquals(5, products.size(), "5件取得できるはず");
    }

    // --- Q5: 条件付き検索 ---
    @Test
    @Order(5)
    @DisplayName("Q5: 条件付き検索が例外なしで完了する")
    void testSelectWithCondition() {
        assertDoesNotThrow(
            () -> JdbcPractice.q5_selectWithCondition(),
            "条件付き検索が正常に完了するはず"
        );
    }

    // --- Q6: データ更新 ---
    @Test
    @Order(6)
    @DisplayName("Q6: りんごの価格が180に更新される")
    void testUpdate() throws SQLException {
        assertDoesNotThrow(() -> JdbcPractice.q6_update());

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = conn.prepareStatement(
                 "SELECT price FROM products WHERE name = ?")) {
            ps.setString(1, "りんご");
            ResultSet rs = ps.executeQuery();
            assertTrue(rs.next(), "りんごが存在するはず");
            assertEquals(180, rs.getInt("price"), "価格が180に更新されるはず");
        }
    }

    // --- Q7: データ削除 ---
    @Test
    @Order(7)
    @DisplayName("Q7: メロンが削除される")
    void testDelete() throws SQLException {
        assertDoesNotThrow(() -> JdbcPractice.q7_delete());

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = conn.prepareStatement(
                 "SELECT COUNT(*) FROM products WHERE name = ?")) {
            ps.setString(1, "メロン");
            ResultSet rs = ps.executeQuery();
            rs.next();
            assertEquals(0, rs.getInt(1), "メロンは削除されているはず");
        }
    }

    // --- Q8: PreparedStatement ---
    @Test
    @Order(8)
    @DisplayName("Q8: PreparedStatementで安全に検索できる")
    void testPreparedStatement() {
        assertDoesNotThrow(
            () -> JdbcPractice.q8_preparedStatement(),
            "PreparedStatementが正常に動作するはず"
        );
    }

    // --- Q9: トランザクション ---
    @Test
    @Order(9)
    @DisplayName("Q9: トランザクションで在庫移動が正しく行われる")
    void testTransaction() throws SQLException {
        // 事前の在庫を取得
        int bananaStockBefore, mikanStockBefore;
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT stock FROM products WHERE name = 'バナナ'");
            rs.next();
            bananaStockBefore = rs.getInt(1);
            rs = stmt.executeQuery("SELECT stock FROM products WHERE name = 'みかん'");
            rs.next();
            mikanStockBefore = rs.getInt(1);
        }

        assertDoesNotThrow(() -> JdbcPractice.q9_transaction());

        // 事後の在庫を確認
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT stock FROM products WHERE name = 'バナナ'");
            rs.next();
            assertEquals(bananaStockBefore - 10, rs.getInt(1), "バナナの在庫が10減るはず");
            rs = stmt.executeQuery("SELECT stock FROM products WHERE name = 'みかん'");
            rs.next();
            assertEquals(mikanStockBefore + 10, rs.getInt(1), "みかんの在庫が10増えるはず");
        }
    }

    // --- Q10: バッチ処理 ---
    @Test
    @Order(10)
    @DisplayName("Q10: バッチ処理で1000件挿入される")
    void testBatch() throws SQLException {
        assertDoesNotThrow(() -> JdbcPractice.q10_batch());

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM batch_test")) {
            rs.next();
            assertEquals(1000, rs.getInt(1), "1000件挿入されるはず");
        }
    }

    // --- Q11: 集約関数 ---
    @Test
    @Order(11)
    @DisplayName("Q11: 集約関数が例外なしで完了する")
    void testAggregate() {
        assertDoesNotThrow(
            () -> JdbcPractice.q11_aggregate(),
            "集約関数の実行が正常に完了するはず"
        );
    }

    // --- Q12: try-with-resources ---
    @Test
    @Order(12)
    @DisplayName("Q12: try-with-resourcesで安全にクエリ実行できる")
    void testTryWithResources() {
        assertDoesNotThrow(
            () -> JdbcPractice.q12_tryWithResources(),
            "try-with-resourcesパターンが正常に動作するはず"
        );
    }
}
