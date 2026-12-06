class Solution {
    private static final long MOD = 1_000_000_007L;

    public int monkeyMove(int n) {
        long totalWays = modPow(2L, n, MOD);
        return (int) ((totalWays - 2 + MOD) % MOD);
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