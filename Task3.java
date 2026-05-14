import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Task3 {

    // FIX: Replace plain `int processedCount` with AtomicInteger.
    //      A plain int is NOT thread-safe: the compound operation
    //      "read → increment → write" (processedCount++) is three
    //      separate CPU instructions.  When ten threads execute
    //      concurrently, multiple threads can read the same stale
    //      value, each increment it to the same new value, and write
    //      it back — so some increments are silently lost.
    //      AtomicInteger.incrementAndGet() performs the read-modify-write
    //      atomically using a compare-and-swap (CAS) CPU instruction,
    //      guaranteeing that every processed record is counted exactly once.
    private AtomicInteger processedCount = new AtomicInteger(0);

    public void process(List<StatementRecord> records) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);
                processedCount.incrementAndGet(); // FIX: atomic increment instead of processedCount++
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
    }

    public int getProcessedCount() {
        return processedCount.get(); // FIX: read via .get() to match AtomicInteger API
    }

    // ---------------------------------------------------------------------------
    // Stubs so the file compiles stand-alone
    // ---------------------------------------------------------------------------
    static class StatementRecord {}

    private void processRecord(StatementRecord record) {
        // existing logic — not modified per constraint
    }
}
