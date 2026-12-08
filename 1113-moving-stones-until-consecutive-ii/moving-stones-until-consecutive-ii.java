import java.util.Arrays;

class Solution {
    public int[] numMovesStonesII(int[] stones) {
        int n = stones.length;
        Arrays.sort(stones);

        int totalGaps = (stones[n - 1] - stones[0] + 1) - n;
        int firstGap = stones[1] - stones[0] - 1;
        int lastGap = stones[n - 1] - stones[n - 2] - 1;
        int maxMoves = totalGaps - Math.min(firstGap, lastGap);

        int minMoves = n;
        int left = 0;

        for (int right = 0; right < n; right++) {
            while (stones[right] - stones[left] + 1 > n) {
                left++;
            }

            int stonesInWindow = right - left + 1;
            if (stonesInWindow == n - 1 && stones[right] - stones[left] + 1 == n - 1) {
                minMoves = Math.min(minMoves, 2);
            } else {
                minMoves = Math.min(minMoves, n - stonesInWindow);
            }
        }

        return new int[]{minMoves, maxMoves};
    }
}