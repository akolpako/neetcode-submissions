class Solution {
    public int leastInterval(char[] tasks, int n) {
        TaskScheduler scheduler = new TaskScheduler(tasks, n);

        while(scheduler.schedulingNotFinished()) {
            scheduler.scheduleNext();
        }

        return scheduler.time;
    }

    private static class TaskScheduler {
        private final PriorityQueue<Task> tasks;
        private final Deque<Task> coolingDown;
        private final int coolingDownPeriod;
        private int totalCount = 0;

        private int time = 0;

        private TaskScheduler(char[] tasks, int coolingDownPeriod) {
            this.tasks = new PriorityQueue<>((a,b) -> Integer.compare(
                b.count, a.count
            ));
            this.coolingDownPeriod = coolingDownPeriod;
            this.coolingDown = new ArrayDeque<>();

            Task[] index = new Task[26];
            for (char c : tasks) {
                Task t = index[c - 'A'];
                if (t == null) {
                    t = new Task();
                    index[c - 'A'] = t;
                }
                t.count++;
                totalCount++;
            }

            for (Task t : index) {
                if (t != null) {
                    this.tasks.offer(t);
                }
            }
            
        }

        private boolean schedulingNotFinished() {
            return totalCount > 0;
        }

        private void scheduleNext() {
            time++;
            
            if (!coolingDown.isEmpty()) {
                Task candidate = coolingDown.peek();
                if (candidate.availableAt <= time) {
                    coolingDown.poll();
                    tasks.offer(candidate);
                }
            }

            Task nextTask = null;
            if (!tasks.isEmpty()) {
                nextTask = tasks.poll();
            }

            if (nextTask != null) {
                useTask(nextTask);
            }
        }

        private void useTask(Task t) {
            totalCount--;
            t.count--;
            if (t.count > 0) {
                t.availableAt = time + coolingDownPeriod + 1;
                coolingDown.offer(t);
            }
        }
    }

    private static class Task {

        private int count = 0;
        private int availableAt = 0;

        private int count() {
            return count;
        }

        private void use() {
            count--;
        }

        private static boolean canBeUsed(Task t) {
            return t != null && t.count > 0;
        }
    }
}
