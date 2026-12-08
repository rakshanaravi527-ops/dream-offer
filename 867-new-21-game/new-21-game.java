class Solution {
    public double new21Game(int n, int k, int maxPts) {
        if (k == 0 || n >= k - 1 + maxPts) {
            return 1.0;
        }

        double[] dp = new double[n + 1];
        double windowSum = 0.0;

        for (int x = k; x <= n; x++) {
            dp[x] = 1.0;
            windowSum += dp[x];
        }

        for (int x = k - 1; x >= 0; x--) {
            dp[x] = windowSum / maxPts;

            
            windowSum += dp[x];
            if (x + maxPts <= n) {
                windowSum -= dp[x + maxPts];
            }
        }

        return dp[0];
    }
}