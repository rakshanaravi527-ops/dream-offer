class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] leftAP = new int[n];
        leftAP[0] = 1;
        leftAP[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                leftAP[i] = leftAP[i - 1] + 1;
            } else {
                leftAP[i] = 2;
            }
            ans = Math.max(ans, leftAP[i]);
        }

        int[] rightAP = new int[n];
        rightAP[n - 1] = 1;
        rightAP[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                rightAP[i] = rightAP[i + 1] + 1;
            } else {
                rightAP[i] = 2;
            }
            ans = Math.max(ans, rightAP[i]);
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, leftAP[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, rightAP[i + 1] + 1);
            }
        }

        // Bridge across i when nums[i+1] - nums[i-1] = 2 * d
        for (int i = 1; i <= n - 2; i++) {
            long span = (long) nums[i + 1] - nums[i - 1];
            if (span % 2 == 0) {
                long d = span / 2;
                boolean leftOk = (i == 1) || ((long) nums[i - 1] - nums[i - 2] == d);
                boolean rightOk = (i == n - 2) || ((long) nums[i + 2] - nums[i + 1] == d);
                if (leftOk && rightOk) {
                    ans = Math.max(ans, leftAP[i - 1] + rightAP[i + 1] + 1);
                }
            }
        }

        // Number of consecutive steps with identical diff starting at k (for k in 0..n-2)
        int[] rightSameStep = new int[n - 1];
        for (int k = 0; k < n - 1; k++) {
            rightSameStep[k] = 1;
        }
        for (int k = n - 3; k >= 0; k--) {
            if ((long) nums[k + 2] - nums[k + 1] == (long) nums[k + 1] - nums[k]) {
                rightSameStep[k] = rightSameStep[k + 1] + 1;
            }
        }

        // Number of consecutive steps with identical diff ending at k (for k in 1..n-1)
        int[] leftSameStep = new int[n];
        for (int k = 1; k < n; k++) {
            leftSameStep[k] = 1;
        }
        for (int k = 2; k < n; k++) {
            if ((long) nums[k] - nums[k - 1] == (long) nums[k - 1] - nums[k - 2]) {
                leftSameStep[k] = leftSameStep[k - 1] + 1;
            }
        }

        // Change nums[i] (i >= 2) to continue left step d = nums[i-1] - nums[i-2]
        for (int i = 2; i < n; i++) {
            long d = (long) nums[i - 1] - nums[i - 2];
            int cur = leftAP[i - 1] + 1;
            if (i + 1 < n && (long) nums[i + 1] - nums[i - 1] == 2 * d) {
                cur += 1;
                if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                    cur += rightSameStep[i + 1];
                }
            }
            ans = Math.max(ans, cur);
        }

        // Change nums[i] (i <= n - 3) to continue right step d = nums[i+2] - nums[i+1]
        for (int i = 0; i <= n - 3; i++) {
            long d = (long) nums[i + 2] - nums[i + 1];
            int cur = rightAP[i + 1] + 1;
            if (i - 1 >= 0 && (long) nums[i + 1] - nums[i - 1] == 2 * d) {
                cur += 1;
                if (i - 2 >= 0 && (long) nums[i - 1] - nums[i - 2] == d) {
                    cur += leftSameStep[i - 1];
                }
            }
            ans = Math.max(ans, cur);
        }

        return ans;
    }
}