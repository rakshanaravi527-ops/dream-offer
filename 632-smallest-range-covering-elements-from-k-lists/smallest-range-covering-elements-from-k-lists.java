
import java.util.*;

class Solution {

    public int[] smallestRange(List<List<Integer>> nums) {

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int maxValue = Integer.MIN_VALUE;

        // Insert first element from every list
        for (int i = 0; i < nums.size(); i++) {

            int value = nums.get(i).get(0);

            pq.offer(new int[]{value, i, 0});

            maxValue = Math.max(maxValue, value);
        }

        int start = 0;
        int end = Integer.MAX_VALUE;

        while (pq.size() == nums.size()) {

            // Get minimum element
            int[] current = pq.poll();

            int minValue = current[0];
            int listIndex = current[1];
            int elementIndex = current[2];

            // Update smallest range
            if (maxValue - minValue < end - start) {
                start = minValue;
                end = maxValue;
            }

            // Move to next element in the same list
            if (elementIndex + 1 < nums.get(listIndex).size()) {

                int nextValue =
                    nums.get(listIndex).get(elementIndex + 1);

                pq.offer(new int[]{
                    nextValue, listIndex, elementIndex + 1
                });

                maxValue = Math.max(maxValue, nextValue);

            } else {
                break;
            }
        }

        return new int[]{start, end};
    }
}
