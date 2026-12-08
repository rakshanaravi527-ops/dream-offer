import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean queryString(String s, int n) {
        Set<Integer> seen = new HashSet<>();
        int len = s.length();
        int maxBits = Math.min(30, len);

        for (int i = 0; i < len; i++) {
            int val = 0;
            int end = Math.min(len, i + maxBits);

            for (int j = i; j < end; j++) {
                val = (val << 1) | (s.charAt(j) - '0');
                if (val >= 1 && val <= n) {
                    seen.add(val);
                }
            }
        }

        for (int x = n; x >= 1; x--) {
            if (!seen.contains(x)) {
                return false;
            }
        }

        return true;
    }
}