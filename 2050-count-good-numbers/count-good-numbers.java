class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countGoodNumbers(long n) {
        long evenCount = (n + 1) / 2;
        long oddCount = n / 2;

        long evenWays = modPow(5, evenCount, MOD);
        long oddWays = modPow(4, oddCount, MOD);

        return (int) ((evenWays * oddWays) % MOD);
    }

    private long modPow(long base, long exp, long mod) {
        if (exp == 0) {
            return 1L % mod;
        }
        long half = modPow(base, exp / 2, mod);
        long result = (half * half) % mod;
        if ((exp & 1L) == 1L) {
            result = (result * (base % mod)) % mod;
        }
        return result;
    }
}