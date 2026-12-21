class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        // Offset diff by 1000 so indices stay non-negative (max run < 1000)
        memo = new Boolean[n1 + 1][n2 + 1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (i == n1 && j == n2) {
            return diff == 0;
        }

        int offset = diff + 1000;
        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean ans = false;

        // Case 1: s1 has an unmatched letter to consume against s2's wildcard debt (diff < 0)
        if (i < n1 && !Character.isDigit(s1.charAt(i)) && diff < 0) {
            ans = dfs(s1, s2, i + 1, j, diff + 1);
        }
        // Case 2: s2 has an unmatched letter to consume against s1's wildcard debt (diff > 0)
        else if (j < n2 && !Character.isDigit(s2.charAt(j)) && diff > 0) {
            ans = dfs(s1, s2, i, j + 1, diff - 1);
        }
        // Case 3: Both are aligned (diff == 0) and both point to letters
        else if (i < n1 && j < n2 && !Character.isDigit(s1.charAt(i)) && !Character.isDigit(s2.charAt(j)) && diff == 0) {
            if (s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }
        // Case 4: Consume digit runs from s1 and/or s2 to shift diff
        else {
            if (i < n1 && Character.isDigit(s1.charAt(i))) {
                int val = 0;
                for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                    val = val * 10 + (s1.charAt(k) - '0');
                    if (dfs(s1, s2, k + 1, j, diff + val)) {
                        ans = true;
                        break;
                    }
                }
            }
            if (!ans && j < n2 && Character.isDigit(s2.charAt(j))) {
                int val = 0;
                for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                    val = val * 10 + (s2.charAt(k) - '0');
                    if (dfs(s1, s2, i, k + 1, diff - val)) {
                        ans = true;
                        break;
                    }
                }
            }
        }

        memo[i][j][offset] = ans;
        return ans;
    }
}