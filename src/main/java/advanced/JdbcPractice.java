package advanced;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC によるデータベース接続の練習
 *
 * このファイルでは H2 Database（インメモリDB）を使います。
 * 外部DBのインストール不要で、JARを追加するだけで動きます。
 *
 * ■ 準備手順:
 *   1. https://h2database.com から h2-*.jar をダウンロード
 *      または Maven/Gradle で依存関係を追加:
 *        Maven:  <dependency>
 *                  <groupId>com.h2database</groupId>
 *                  <artifactId>h2</artifactId>
 *                  <version>2.2.224</version>
 *                </dependency>
 *   2. コンパイル・実行時にクラスパスに含める:
 *        javac -cp h2-2.2.224.jar advanced/JdbcPractice.java
 *        java -cp .:h2-2.2.224.jar advanced.JdbcPractice
 *
 * 各メソッドのTODO部分を実装してください。
 */
public class JdbcPractice {

    // H2 インメモリDB接続情報
    private static final String URL = "jdbc:h2:mem:practice;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    record Product(int id, String name, int price, int stock) {
        @Override
        public String toString() {
            return String.format("Product{id=%d, name='%s', price=%d, stock=%d}", id, name, price, stock);
        }
    }

    public static void main(String[] args) {
        try {
            System.out.println("=== Q1: 接続テスト ===");
            q1_connect();

            System.out.println("\n=== Q2: テーブル作成 ===");
            q2_createTable();

            System.out.println("\n=== Q3: データ挿入 (INSERT) ===");
            q3_insert();

            System.out.println("\n=== Q4: データ取得 (SELECT) ===");
            q4_selectAll();

            System.out.println("\n=== Q5: 条件付き検索 (WHERE) ===");
            q5_selectWithCondition();

            System.out.println("\n=== Q6: データ更新 (UPDATE) ===");
            q6_update();

            System.out.println("\n=== Q7: データ削除 (DELETE) ===");
            q7_delete();

            System.out.println("\n=== Q8: PreparedStatement でSQLインジェクション対策 ===");
            q8_preparedStatement();

            System.out.println("\n=== Q9: トランザクション ===");
            q9_transaction();

            System.out.println("\n=== Q10: バッチ処理 ===");
            q10_batch();

            System.out.println("\n=== Q11: 集約関数 (COUNT, SUM, AVG) ===");
            q11_aggregate();

            System.out.println("\n=== Q12: try-with-resources で確実にクローズ ===");
            q12_tryWithResources();

        } catch (SQLException e) {
            System.err.println("SQLエラー: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // --- Q1: データベースに接続して接続情報を表示 ---
    public static void q1_connect() throws SQLException {
        // TODO: DriverManager.getConnection() で接続
        // 接続のメタデータ（DB名、バージョン）を出力
        // ヒント: connection.getMetaData().getDatabaseProductName()
        // 必ず接続をクローズすること
    }

    // --- Q2: productsテーブルを作成 ---
    public static void q2_createTable() throws SQLException {
        // TODO: 以下のCREATE TABLE文を実行
        // CREATE TABLE IF NOT EXISTS products (
        //   id INT PRIMARY KEY AUTO_INCREMENT,
        //   name VARCHAR(100) NOT NULL,
        //   price INT NOT NULL,
        //   stock INT DEFAULT 0
        // )
        // ヒント: Statement.executeUpdate() を使用
    }

    // --- Q3: データを挿入 ---
    public static void q3_insert() throws SQLException {
        // TODO: 以下のデータをINSERT
        // ("りんご", 150, 100)
        // ("バナナ", 200, 50)
        // ("みかん", 100, 200)
        // ("ぶどう", 350, 30)
        // ("メロン", 1500, 10)
        // ヒント: PreparedStatement + setString/setInt を使用
    }

    // --- Q4: 全データを取得して表示 ---
    public static List<Product> q4_selectAll() throws SQLException {
        List<Product> products = new ArrayList<>();
        // TODO: SELECT * FROM products を実行
        // ResultSetからProductレコードに変換してリストに追加
        // ヒント: rs.getInt("id"), rs.getString("name") 等
        System.out.println("全商品:");
        products.forEach(System.out::println);
        return products;
    }

    // --- Q5: 価格が200以上の商品を検索 ---
    public static void q5_selectWithCondition() throws SQLException {
        // TODO: WHERE price >= 200 の条件で検索
        // PreparedStatementのパラメータで値をバインド
        System.out.println("200円以上の商品:");
    }

    // --- Q6: 商品の価格を更新 ---
    public static void q6_update() throws SQLException {
        // TODO: 「りんご」の価格を180に更新
        // UPDATE products SET price = ? WHERE name = ?
        // 更新件数を出力
    }

    // --- Q7: 在庫0の商品を削除（まず在庫を0にしてから削除） ---
    public static void q7_delete() throws SQLException {
        // TODO:
        // 1. メロンの在庫を0に更新
        // 2. 在庫が0の商品を削除
        // 3. 削除件数を出力
    }

    // --- Q8: SQLインジェクションの危険性と対策 ---
    public static void q8_preparedStatement() throws SQLException {
        // 危険な例（実行しないこと！コメントとして理解する）:
        // String input = "'; DROP TABLE products; --";
        // stmt.execute("SELECT * FROM products WHERE name = '" + input + "'");

        // TODO: PreparedStatementで安全に検索を実装
        // ユーザ入力を模擬: searchName = "りんご"
        String searchName = "りんご";
        // PreparedStatementで安全に検索して結果を出力
    }

    // --- Q9: トランザクション（在庫の移動を原子的に処理） ---
    public static void q9_transaction() throws SQLException {
        // TODO: 「バナナの在庫を10減らし、みかんの在庫を10増やす」処理を
        // トランザクションで実装
        //
        // 1. connection.setAutoCommit(false)
        // 2. バナナの在庫を-10
        // 3. みかんの在庫を+10
        // 4. connection.commit()
        // エラー時は connection.rollback()
        //
        // ヒント: try-catch-finally または try-with-resources を使う
    }

    // --- Q10: バッチ処理で大量データを効率的に挿入 ---
    public static void q10_batch() throws SQLException {
        // TODO: 新しいテーブル batch_test を作成し、
        // addBatch() + executeBatch() で1000件のデータを一括挿入
        //
        // CREATE TABLE batch_test (id INT, value VARCHAR(50))
        //
        // ヒント:
        // ps.setInt(1, i);
        // ps.setString(2, "item_" + i);
        // ps.addBatch();
        // ...
        // ps.executeBatch();
    }

    // --- Q11: 集約関数を使う ---
    public static void q11_aggregate() throws SQLException {
        // TODO: 以下を実行して結果を出力
        // 1. SELECT COUNT(*) FROM products
        // 2. SELECT SUM(price) FROM products
        // 3. SELECT AVG(price) FROM products
        // 4. SELECT MAX(price), MIN(price) FROM products
    }

    // --- Q12: try-with-resources のパターン ---
    public static void q12_tryWithResources() throws SQLException {
        // TODO: try-with-resources を使って Connection, PreparedStatement,
        // ResultSet を確実にクローズするパターンを実装
        //
        // try (Connection conn = DriverManager.getConnection(...);
        //      PreparedStatement ps = conn.prepareStatement(...);
        //      ResultSet rs = ps.executeQuery()) {
        //     ...
        // }
        //
        // 全商品を取得して表示
    }

    // ユーティリティ: 接続を取得
    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
