public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        TaskQueue q = new TaskQueue();
        q.add("low", 5);
        q.add("urgent-1", 1);
        q.add("mid", 3);
        q.add("urgent-2", 1);
        check(q.size() == 4, "size after adds");
        check("urgent-1".equals(q.poll().getName()), "highest priority first");
        check("urgent-2".equals(q.poll().getName()), "FIFO within same priority");
        check("mid".equals(q.poll().getName()), "then priority 3");
        check("low".equals(q.peek().getName()), "peek does not remove");

        TaskQueue q2 = new TaskQueue();
        TaskQueue.Task t = q2.add("flaky", 1);
        TaskQueue.Task running = q2.poll();
        check(q2.retryOrDeadLetter(running, 2), "first failure requeued");
        running = q2.poll();
        check(q2.retryOrDeadLetter(running, 2), "second failure requeued");
        running = q2.poll();
        check(!q2.retryOrDeadLetter(running, 2), "third failure dead-lettered");
        check(q2.deadLetters().size() == 1 && q2.deadLetters().get(0) == running, "dead letter recorded");
        check(q2.poll() == null, "empty queue polls null");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
