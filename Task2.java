/**
 * Task 2 — Diagnose: ConcurrentModificationException
 *
 * Written analysis embedded as Javadoc / comments (mirrors ANALYSIS.md content).
 */
public class Task2Analysis {

    /*
     * -----------------------------------------------------------------------
     * Q1 — What is the exact cause of ConcurrentModificationException in Java?
     * -----------------------------------------------------------------------
     *
     * Java's fail-fast iterators (used by ArrayList, HashMap, etc.) maintain an
     * internal `modCount` counter that is incremented on every structural
     * modification (add, remove, set on the backing list).  When an iterator is
     * created it snapshots this value as `expectedModCount`.  Every call to
     * Iterator.next() or Iterator.remove() compares the current `modCount`
     * against `expectedModCount`; if they differ it throws
     * ConcurrentModificationException — even if only a single thread is
     * involved.
     *
     * This is a *best-effort* detection mechanism, not a hard concurrency
     * guarantee.  It exists to catch programming errors (modifying a collection
     * while iterating over it) rather than to provide thread-safety.
     *
     * -----------------------------------------------------------------------
     * Q2 — What code pattern at line 142 most likely triggered this error?
     * -----------------------------------------------------------------------
     *
     * The stack trace points to:
     *   filterTransactions (StatementProcessorService.java:142)
     *
     * The most likely pattern is removing elements from an ArrayList *directly*
     * via the list reference while an enhanced for-loop (or explicit iterator)
     * is still active over that same list.  Example:
     *
     *   for (Transaction t : transactions) {          // iterator created here
     *       if (shouldFilter(t)) {
     *           transactions.remove(t);               // line 142 — structural mod → CME
     *       }
     *   }
     *
     * Under concurrent load a second thread calling processStatement() could
     * share the same list reference and mutate it concurrently, which also
     * triggers CME.  Either scenario is consistent with the trace.
     *
     * -----------------------------------------------------------------------
     * Q3 — Minimal code change that resolves this safely
     * -----------------------------------------------------------------------
     *
     * Option A — Use Iterator.remove() (single-threaded, safest minimal fix):
     *
     *   Iterator<Transaction> it = transactions.iterator();
     *   while (it.hasNext()) {
     *       if (shouldFilter(it.next())) {
     *           it.remove();   // FIX: removes via the iterator — does not trigger CME
     *       }
     *   }
     *
     * Option B — removeIf() (Java 8+, one liner, preferred):
     *
     *   transactions.removeIf(t -> shouldFilter(t));  // FIX: atomic iteration + removal
     *
     * If the root cause is cross-thread mutation, the list itself must be
     * protected — e.g. replaced with a CopyOnWriteArrayList or guarded by a
     * synchronized block — but that would exceed the "minimal change" scope
     * requested.  The Iterator/removeIf fix addresses the single-threaded
     * in-loop removal pattern shown above.
     */
}
