/** Demo: enqueue mixed priorities, drain, show a retry exhausting to dead-letter. */
public class TaskQueueDemo {
    public static void main(String[] args) {
        TaskQueue q = new TaskQueue();
        q.add("send email digest", 3);
        q.add("fix production bug", 1);
        q.add("write docs", 2);
        q.add("also urgent", 1);
        System.out.println("order of execution:");
        TaskQueue.Task t;
        while ((t = q.poll()) != null) System.out.println("  " + t);

        TaskQueue.Task flaky = q.add("flaky network job", 1);
        TaskQueue.Task running = q.poll();
        while (q.retryOrDeadLetter(running, 2)) {
            System.out.println("retrying: " + running);
            running = q.poll();
        }
        System.out.println("dead letters: " + q.deadLetters());
    }
}
