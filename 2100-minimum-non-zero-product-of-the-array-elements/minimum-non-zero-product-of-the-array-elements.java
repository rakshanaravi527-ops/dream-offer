class Solution {
    private static final long MOD = 1_000_000_007L;

    public int minNonZeroProduct(int p) {
        if (p == 1) {
            return 1;
        }

        long maxVal = (1L << p) - 1;          // 2^p - 1
        long pairCount = (1L << (p - 1)) - 1; // (2^p - 2) / 2 = 2^(p-1) - 1
        long base = maxVal - 1;               // 2^p - 2

        long pairProduct = modPow(base, pairCount, MOD);
        long ans = (pairProduct * (maxVal % MOD)) % MOD;
        return (int) ans;
    }

    private long modPow(long base, long exp, long mod) {
        long res = 1L;
        long cur = base % mod;
        long e = exp;

        while (e > 0) {
            if ((e & 1L) == 1L) {
                res = (res * cur) % mod;
            }
            cur = (cur * cur) % mod;
            e >>= 1;
        }

        return res;
    }
}