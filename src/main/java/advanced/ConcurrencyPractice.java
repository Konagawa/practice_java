package advanced;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 並列処理（Concurrency）の練習
 * Thread, ExecutorService, CompletableFuture, 同期処理を学びます。
 * 各メソッドのTODO部分を実装してください。
 */
public class ConcurrencyPractice {

    public static void main(String[] args) throws Exception {
        System.out.println("=== Q1: Threadの基本 ===");
        q1_basicThread();

        System.out.println("\n=== Q2: Runnableインターフェース ===");
        q2_runnable();

        System.out.println("\n=== Q3: スレッドの競合（問題を体験する） ===");
        q3_raceCondition();

        System.out.println("\n=== Q4: synchronizedで排他制御 ===");
        q4_synchronized();

        System.out.println("\n=== Q5: AtomicIntegerの利用 ===");
        q5_atomic();

        System.out.println("\n=== Q6: ReentrantLock ===");
        q6_reentrantLock();

        System.out.println("\n=== Q7: ExecutorServiceの基本 ===");
        q7_executorService();

        System.out.println("\n=== Q8: Callable + Future ===");
        q8_callableFuture();

        System.out.println("\n=== Q9: CompletableFuture - 基本 ===");
        q9_completableFutureBasic();

        System.out.println("\n=== Q10: CompletableFuture - チェーン ===");
        q10_completableFutureChain();

        System.out.println("\n=== Q11: CompletableFuture - 並列実行と合成 ===");
        q11_completableFutureCombine();

        System.out.println("\n=== Q12: CountDownLatch ===");
        q12_countDownLatch();
    }

    // --- Q1: Threadクラスを継承してスレッドを作成 ---
    public static void q1_basicThread() throws InterruptedException {
        // TODO: Threadを継承した内部クラスまたは匿名クラスを作成
        // run()メソッドで「サブスレッド: [スレッド名]」と出力
        // スレッドを起動し、join()で終了を待つ
        System.out.println("メインスレッド: " + Thread.currentThread().getName());
    }

    // --- Q2: Runnableをラムダで実装 ---
    public static void q2_runnable() throws InterruptedException {
        // TODO: Runnableをラムダ式で作成し、Threadに渡して起動
        // 「Runnable実行中: [スレッド名]」と出力
        // 3つのスレッドを作成し、全てjoin()で待つ
    }

    // --- Q3: 競合状態を体験する ---
    // synchronizedなしで同じカウンタに複数スレッドからアクセス
    public static void q3_raceCondition() throws InterruptedException {
        final int[] counter = {0}; // 配列にして擬似的にミュータブルにする
        int numThreads = 10;
        int incrementsPerThread = 10000;

        // TODO: numThreads個のスレッドを作成
        // 各スレッドで counter[0] を incrementsPerThread 回インクリメント
        // 全スレッドをjoinで待つ
        // 結果を出力（期待値100000だが、競合により一致しないことが多い）

        System.out.println("カウンタ値: " + counter[0] + " (期待値: 100000 - 競合で一致しないことが多い)");
    }

    // --- Q4: synchronized で正しく排他制御 ---
    public static void q4_synchronized() throws InterruptedException {
        // TODO: synchronizedブロックまたはメソッドを使って
        // Q3と同じ処理を競合なしで実装
        // カウンタは必ず100000になるはず
        int[] counter = {0};
        Object lock = new Object();
        int numThreads = 10;
        int incrementsPerThread = 10000;

        // TODO: synchronized(lock) を使ってスレッドセーフに実装

        System.out.println("カウンタ値: " + counter[0] + " (期待値: 100000)");
    }

    // --- Q5: AtomicInteger ---
    public static void q5_atomic() throws InterruptedException {
        AtomicInteger counter = new AtomicInteger(0);
        int numThreads = 10;
        int incrementsPerThread = 10000;

        // TODO: AtomicIntegerのincrementAndGet()を使って
        // スレッドセーフにカウントアップ

        System.out.println("カウンタ値: " + counter.get() + " (期待値: 100000)");
    }

    // --- Q6: ReentrantLock ---
    public static void q6_reentrantLock() throws InterruptedException {
        ReentrantLock lock = new ReentrantLock();
        int[] sharedResource = {0};
        int numThreads = 5;

        // TODO: lock.lock() / lock.unlock() を try-finally で使って
        // sharedResource[0] に各スレッドが 20000 回加算
        // ヒント: unlock は必ず finally ブロックで呼ぶ

        System.out.println("カウンタ値: " + sharedResource[0] + " (期待値: 100000)");
    }

    // --- Q7: ExecutorService ---
    public static void q7_executorService() throws InterruptedException {
        // TODO: Executors.newFixedThreadPool(3) でスレッドプールを作成
        // 5つのタスク（Runnable）をsubmit
        // 各タスクは「タスクN実行中: [スレッド名]」と出力後、500ms sleep
        // shutdown() と awaitTermination() で完了を待つ

        System.out.println("全タスク完了");
    }

    // --- Q8: Callable + Future で戻り値を取得 ---
    public static void q8_callableFuture() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // TODO: 3つのCallable<Integer>を作成
        // 各Callableは異なる計算（例: 1～100の合計, 1～200の合計, 1～300の合計）を行い結果を返す
        // Future.get() で結果を取得して出力

        // ヒント:
        // Callable<Integer> task1 = () -> { ... return result; };
        // Future<Integer> future1 = executor.submit(task1);

        executor.shutdown();
    }

    // --- Q9: CompletableFuture 基本 ---
    public static void q9_completableFutureBasic() throws Exception {
        // TODO: CompletableFuture.supplyAsync() で非同期に文字列を生成
        // thenApply() で大文字に変換
        // thenAccept() で結果を出力
        // get() で完了を待つ

        // 例: supplyAsync(() -> "hello world")
        //     .thenApply(String::toUpperCase)
        //     .thenAccept(System.out::println)
    }

    // --- Q10: CompletableFuture チェーン ---
    public static void q10_completableFutureChain() throws Exception {
        // TODO: 以下の非同期処理チェーンを実装
        // 1. supplyAsync で ユーザID "U001" を返す
        // 2. thenApply で ユーザ名を取得（模擬: "U001" → "田中太郎"）
        // 3. thenApply で 挨拶文を生成 ("こんにちは、田中太郎さん！")
        // 4. thenAccept で 出力
        // 5. exceptionally でエラーハンドリング

        // ヒント: 各ステップで Thread.sleep(100) を入れると非同期感が出る
    }

    // --- Q11: CompletableFuture 並列 + allOf ---
    public static void q11_completableFutureCombine() throws Exception {
        // TODO: 3つの独立した非同期処理を並列実行
        // - fetchPrice(): 500ms後に 1500 を返す
        // - fetchQuantity(): 300ms後に 3 を返す
        // - fetchDiscount(): 400ms後に 0.1 を返す
        // CompletableFuture.allOf() で全完了を待ち、
        // 合計金額 = price * quantity * (1 - discount) を計算して出力
        // 期待値: 4050.0

        // ヒント:
        // CompletableFuture<Integer> priceFuture = CompletableFuture.supplyAsync(() -> { ... });
        // CompletableFuture.allOf(priceFuture, quantityFuture, discountFuture).join();
    }

    // --- Q12: CountDownLatch で複数スレッドの完了を待つ ---
    public static void q12_countDownLatch() throws InterruptedException {
        int workerCount = 3;
        CountDownLatch latch = new CountDownLatch(workerCount);

        // TODO: workerCount個のスレッドを作成
        // 各スレッドは作業（sleep）後に latch.countDown() を呼ぶ
        // メインスレッドは latch.await() で全スレッドの完了を待つ

        // 各ワーカーは「ワーカーN: 作業完了」と出力

        // latch.await() はTODO実装後に有効になる
        // 未実装の場合はタイムアウトを設けて安全に終了
        boolean completed = latch.await(5, TimeUnit.SECONDS);
        System.out.println("全ワーカー完了 - メイン処理を続行");
    }
}
