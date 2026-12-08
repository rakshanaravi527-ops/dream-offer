class Solution {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        int n = nums.length;
        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        int firstBeforeSecond = bestPairSum(prefix, n, firstLen, secondLen);
        int secondBeforeFirst = bestPairSum(prefix, n, secondLen, firstLen);

        return Math.max(firstBeforeSecond, secondBeforeFirst);
    }

    private int bestPairSum(int[] prefix, int n, int firstLen, int secondLen) {
        int maxFirst = 0;
        int best = 0;

        for (int i = firstLen + secondLen - 1; i < n; i++) {
            int firstEnd = i - secondLen;
            int firstSum = prefix[firstEnd + 1] - prefix[firstEnd + 1 - firstLen];
            if (firstSum > maxFirst) {
                maxFirst = firstSum;
            }

            int secondSum = prefix[i + 1] - prefix[i + 1 - secondLen];
            if (maxFirst + secondSum > best) {
                best = maxFirst + secondSum;
            }
        }

        return best;
    }
}