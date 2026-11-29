
import java.util.Arrays;

class Solution {
    public int findLongestChain(int[][] pairs) {

        // Sort based on ending value
        Arrays.sort(pairs, (a, b) -> a[1] - b[1]);

        int count = 0;
        int currentEnd = Integer.MIN_VALUE;

        // Traverse all pairs
        for (int i = 0; i < pairs.length; i++) {

            if (pairs[i][0] > currentEnd) {

                count++;

                currentEnd = pairs[i][1];
            }
        }

        return count;
    }
}
