class Solution {
    public int findLUSlength(String[] strs) {
        int maxLen = -1;

        for (int i = 0; i < strs.length; i++) {
            boolean isUncommon = true;

            for (int j = 0; j < strs.length; j++) {
                if (i == j) {
                    continue;
                }
                // If strs[i] is a subsequence of another string, it cannot be uncommon
                if (isSubsequence(strs[i], strs[j])) {
                    isUncommon = false;
                    break;
                }
            }

            if (isUncommon) {
                maxLen = Math.max(maxLen, strs[i].length());
            }
        }

        return maxLen;
    }

    // Two-pointer check: returns true if 'sub' is a subsequence of 'str'
    private boolean isSubsequence(String sub, String str) {
        if (sub.length() > str.length()) {
            return false;
        }

        int pSub = 0;
        int pStr = 0;

        while (pSub < sub.length() && pStr < str.length()) {
            if (sub.charAt(pSub) == str.charAt(pStr)) {
                pSub++;
            }
            pStr++;
        }

        return pSub == sub.length();
    }
}