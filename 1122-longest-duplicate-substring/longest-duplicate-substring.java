import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    private static final long BASE = 131L;
    private static final long MOD = 1_000_000_000_000_000_003L;

    public String longestDupSubstring(String s) {
        int n = s.length();
        int low = 1;
        int high = n - 1;
        String best = "";

        while (low <= high) {
            int mid = low + (high - low) / 2;
            String dup = findDuplicateOfLength(s, mid);

            if (dup != null) {
                best = dup;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return best;
    }

    private String findDuplicateOfLength(String s, int len) {
        int n = s.length();
        long hash = 0;
        long power = 1;

        for (int i = 0; i < len; i++) {
            hash = (mulMod(hash, BASE) + (s.charAt(i) - 'a' + 1)) % MOD;
            if (i > 0) {
                power = mulMod(power, BASE);
            }
        }

        Map<Long, List<Integer>> seen = new HashMap<>();
        seen.computeIfAbsent(hash, k -> new ArrayList<>()).add(0);

        for (int i = len; i < n; i++) {
            int outChar = s.charAt(i - len) - 'a' + 1;
            int inChar = s.charAt(i) - 'a' + 1;

            long removed = mulMod(outChar, power);
            hash = (hash - removed + MOD) % MOD;
            hash = (mulMod(hash, BASE) + inChar) % MOD;

            int currStart = i - len + 1;
            List<Integer> prevStarts = seen.get(hash);
            if (prevStarts != null) {
                String currSub = s.substring(currStart, i + 1);
                for (int prevStart : prevStarts) {
                    if (s.substring(prevStart, prevStart + len).equals(currSub)) {
                        return currSub;
                    }
                }
            }

            seen.computeIfAbsent(hash, k -> new ArrayList<>()).add(currStart);
        }

        return null;
    }

    private long mulMod(long a, long b) {
        long res = 0;
        a %= MOD;
        while (b > 0) {
            if ((b & 1L) == 1L) {
                res = (res + a) % MOD;
            }
            a = (a + a) % MOD;
            b >>= 1L;
        }
        return res;
    }
}