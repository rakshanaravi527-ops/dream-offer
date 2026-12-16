import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        // {enqueueTime, processingTime, originalIndex}
        int[][] indexedTasks = new int[n][3];
        for (int i = 0; i < n; i++) {
            indexedTasks[i][0] = tasks[i][0];
            indexedTasks[i][1] = tasks[i][1];
            indexedTasks[i][2] = i;
        }

        Arrays.sort(indexedTasks, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> available = new PriorityQueue<>((a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[2], b[2]);
        });

        int[] result = new int[n];
        int resultIdx = 0;
        int taskIdx = 0;
        long currentTime = 0;

        while (resultIdx < n) {
            if (available.isEmpty() && taskIdx < n && currentTime < indexedTasks[taskIdx][0]) {
                currentTime = indexedTasks[taskIdx][0];
            }

            while (taskIdx < n && indexedTasks[taskIdx][0] <= currentTime) {
                available.offer(indexedTasks[taskIdx]);
                taskIdx++;
            }

            int[] nextTask = available.poll();
            currentTime += nextTask[1];
            result[resultIdx++] = nextTask[2];
        }

        return result;
    }
}