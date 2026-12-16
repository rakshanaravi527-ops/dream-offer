import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {
    public int smallestChair(int[][] times, int targetFriend) {
        int n = times.length;
        int targetArrival = times[targetFriend][0];

        Arrays.sort(times, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> availableChairs = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            availableChairs.offer(i);
        }

        PriorityQueue<int[]> occupiedChairs = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        for (int[] time : times) {
            int arrival = time[0];
            int leaving = time[1];

            while (!occupiedChairs.isEmpty() && occupiedChairs.peek()[0] <= arrival) {
                availableChairs.offer(occupiedChairs.poll()[1]);
            }

            int chair = availableChairs.poll();
            if (arrival == targetArrival) {
                return chair;
            }

            occupiedChairs.offer(new int[]{leaving, chair});
        }

        return -1;
    }
}