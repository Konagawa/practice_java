package advanced;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Timeout;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.concurrent.TimeUnit;

/**
 * ConcurrencyPractice のテストクラス
 *
 * ■ 新しいJUnit機能の紹介
 *   @Timeout : テストが指定時間内に完了しなければ失敗とする。
 *              並列処理のテストでは無限ループやデッドロックの検出に有用。
 *              例: @Timeout(value = 5, unit = TimeUnit.SECONDS) → 5秒以内
 */
class ConcurrencyPracticeTest {

    private String captureOutput(ThrowingRunnable action) throws Exception {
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

    @FunctionalInterface
    interface ThrowingRunnable {
        void run() throws Exception;
    }

    @Test
    @DisplayName("Q1: Threadの基本 - サブスレッドが実行される")
    @Timeout(value = 5, unit = TimeUnit.SECONDS)  // ← 5秒以内に終わらなければ失敗
    void testBasicThread() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q1_basicThread);
        assertTrue(output.contains("メインスレッド"), "メインスレッドの出力がある");
        assertTrue(output.contains("サブスレッド"), "サブスレッドの出力がある");
    }

    @Test
    @DisplayName("Q2: Runnable - 3つのスレッドが実行される")
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testRunnable() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q2_runnable);
        assertTrue(output.contains("Runnable実行中"), "Runnableが実行されている");
    }

    @Test
    @DisplayName("Q3: 競合状態 - カウンタが操作される（100000にならなくてもOK）")
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testRaceCondition() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q3_raceCondition);
        assertTrue(output.contains("カウンタ値"), "カウンタ値が出力される");
    }

    @Test
    @DisplayName("Q4: synchronized - カウンタが正確に100000になる")
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testSynchronized() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q4_synchronized);
        assertTrue(output.contains("100000"),
                "synchronizedにより競合なしで100000になるはず。出力: " + output);
    }

    @Test
    @DisplayName("Q5: AtomicInteger - カウンタが正確に100000になる")
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testAtomic() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q5_atomic);
        assertTrue(output.contains("100000"),
                "AtomicIntegerにより100000になるはず。出力: " + output);
    }

    @Test
    @DisplayName("Q6: ReentrantLock - カウンタが正確に100000になる")
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testReentrantLock() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q6_reentrantLock);
        assertTrue(output.contains("100000"),
                "ReentrantLockにより100000になるはず。出力: " + output);
    }

    @Test
    @DisplayName("Q7: ExecutorService - 全タスクが完了する")
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testExecutorService() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q7_executorService);
        assertTrue(output.contains("全タスク完了"), "全タスクが完了するはず");
        assertTrue(output.contains("タスク"), "タスクの実行ログがあるはず");
    }

    @Test
    @DisplayName("Q8: Callable + Future - 計算結果が取得できる")
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testCallableFuture() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q8_callableFuture);
        // 1～100の合計 = 5050 が出力に含まれるはず
        assertTrue(output.contains("5050"),
                "1～100の合計5050が出力に含まれるはず。出力: " + output);
    }

    @Test
    @DisplayName("Q9: CompletableFuture基本 - 文字列が大文字に変換される")
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testCompletableFutureBasic() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q9_completableFutureBasic);
        assertTrue(output.toUpperCase().contains("HELLO"),
                "大文字のHELLOが出力されるはず。出力: " + output);
    }

    @Test
    @DisplayName("Q10: CompletableFuture チェーン - 挨拶文が生成される")
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testCompletableFutureChain() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q10_completableFutureChain);
        assertTrue(output.contains("こんにちは") || output.contains("田中太郎"),
                "挨拶文が出力されるはず。出力: " + output);
    }

    @Test
    @DisplayName("Q11: CompletableFuture 並列合成 - 合計金額4050.0が計算される")
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testCompletableFutureCombine() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q11_completableFutureCombine);
        assertTrue(output.contains("4050"),
                "合計金額4050が出力されるはず。出力: " + output);
    }

    @Test
    @DisplayName("Q12: CountDownLatch - 全ワーカーが完了する")
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testCountDownLatch() throws Exception {
        String output = captureOutput(ConcurrencyPractice::q12_countDownLatch);
        assertTrue(output.contains("全ワーカー完了"), "全ワーカーの完了メッセージがあるはず");
        assertTrue(output.contains("作業完了"), "各ワーカーの完了メッセージがあるはず");
    }
}
