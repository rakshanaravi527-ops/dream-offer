
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Collections;

class Solution {
    public int scheduleCourse(int[][] courses) {

        // Sort courses by deadline
        Arrays.sort(courses, (a, b) -> a[1] - b[1]);

        // Max Heap to store durations
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        int totalTime = 0;

        for (int[] course : courses) {

            int duration = course[0];
            int lastDay = course[1];

            // Add current course
            totalTime += duration;
            pq.offer(duration);

            // If deadline is exceeded, remove longest course
            if (totalTime > lastDay) {
                totalTime -= pq.poll();
            }
        }

        return pq.size();
    }
}
