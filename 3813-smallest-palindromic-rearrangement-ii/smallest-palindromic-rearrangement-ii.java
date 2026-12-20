class Solution {
    public String smallestPalindrome(String s, int k) {
        int n = s.length();
        int half = n / 2;
        int[] freq = new int[26];

        // Count frequencies in the first half only
        for (int i = 0; i < half; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Check if there are at least k distinct palindromic permutations
        long total = countPermutations(freq, half, k);
        if (total < k) {
            return "";
        }

        char[] left = new char[half];
        for (int pos = 0; pos < half; pos++) {
            for (int c = 0; c < 26; c++) {
                if (freq[c] == 0) continue;

                freq[c]--;
                long cnt = countPermutations(freq, half - 1 - pos, k);
                if (cnt >= k) {
                    left[pos] = (char) ('a' + c);
                    break;
                } else {
                    k -= (int) cnt;
                    freq[c]++;
                }
            }
        }

        // Build full palindrome by mirroring the first half
        char[] res = new char[n];
        for (int i = 0; i < half; i++) {
            res[i] = left[i];
            res[n - 1 - i] = left[i];
        }
        if (n % 2 == 1) {
            res[half] = s.charAt(half);
        }

        return new String(res);
    }

    // Counts distinct permutations of freq, capped at limit
    private long countPermutations(int[] freq, int total, int limit) {
        long res = 1;
        int rem = total;
        for (int f : freq) {
            if (f == 0) continue;
            res *= nCr(rem, f, limit);
            if (res >= limit) {
                return limit;
            }
            rem -= f;
        }
        return res;
    }

    // Computes C(n, r) capped at limit to prevent overflow
    private long nCr(int n, int r, int limit) {
        r = Math.min(r, n - r);
        long res = 1;
        for (int i = 1; i <= r; i++) {
            res = res * (n - r + i) / i;
            if (res >= limit) {
                return limit;
            }
        }
        return res;
    }
}