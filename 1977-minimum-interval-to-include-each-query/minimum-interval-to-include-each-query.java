import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length;
        int m = queries.length;

        // Sort intervals by start point ascending
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Pair each query with its original index and sort by query value ascending
        int[][] indexedQueries = new int[m][2];
        for (int j = 0; j < m; j++) {
            indexedQueries[j][0] = queries[j];
            indexedQueries[j][1] = j;
        }
        Arrays.sort(indexedQueries, (a, b) -> Integer.compare(a[0], b[0]));

        // Min-heap storing {intervalSize, rightEndpoint}, ordered by intervalSize ascending
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int[] result = new int[m];
        int i = 0;

        for (int[] query : indexedQueries) {
            int qVal = query[0];
            int origIdx = query[1];

            // Add all intervals that start on or before qVal
            while (i < n && intervals[i][0] <= qVal) {
                int left = intervals[i][0];
                int right = intervals[i][1];
                minHeap.offer(new int[]{right - left + 1, right});
                i++;
            }

            // Remove intervals at the top that end before qVal
            while (!minHeap.isEmpty() && minHeap.peek()[1] < qVal) {
                minHeap.poll();
            }

            result[origIdx] = minHeap.isEmpty() ? -1 : minHeap.peek()[0];
        }

        return result;
    }
}