import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Priority task queue with FIFO tie-breaking and bounded retries.
 * Lower priority number runs first; equal priorities run in arrival order.
 * A task that keeps failing moves to the dead-letter list after maxRetries.
 */
public class TaskQueue {

    public static class Task {
        private final long id;
        private final String name;
        private final int priority;
        private final long seq;
        private int attempts = 0;

        Task(long id, String name, int priority, long seq) {
            this.id = id; this.name = name; this.priority = priority; this.seq = seq;
        }
        public long getId() { return id; }
        public String getName() { return name; }
        public int getPriority() { return priority; }
        public int getAttempts() { return attempts; }
        @Override public String toString() {
            return "Task#" + id + " '" + name + "' p=" + priority + " attempts=" + attempts;
        }
    }

    private final PriorityQueue<Task> queue = new PriorityQueue<>(
        Comparator.comparingInt(Task::getPriority).thenComparingLong(t -> t.seq));
    private final List<Task> deadLetters = new ArrayList<>();
    private long nextId = 1;
    private long nextSeq = 0;

    public Task add(String name, int priority) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("task name required");
        Task t = new Task(nextId++, name, priority, nextSeq++);
        queue.add(t);
        return t;
    }

    public Task poll() { return queue.poll(); }
    public Task peek() { return queue.peek(); }
    public int size() { return queue.size(); }
    public List<Task> deadLetters() { return List.copyOf(deadLetters); }

    /**
     * Requeue a failed task until it exhausts maxRetries, then dead-letter it.
     * @return true if requeued, false if dead-lettered
     */
    public boolean retryOrDeadLetter(Task task, int maxRetries) {
        if (task == null) throw new IllegalArgumentException("task required");
        task.attempts++;
        if (task.attempts <= maxRetries) {
            queue.add(new Task(task.id, task.name, task.priority, nextSeq++));
            // preserve attempts on the requeued copy
            Task requeued = queue.stream().filter(t -> t.id == task.id).findFirst().orElse(task);
            requeued.attempts = task.attempts;
            return true;
        }
        deadLetters.add(task);
        return false;
    }
}
