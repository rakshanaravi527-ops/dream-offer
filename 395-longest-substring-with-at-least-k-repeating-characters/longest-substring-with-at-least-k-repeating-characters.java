class Solution {
    public int longestSubstring(String s, int k) {
        return helper(s, 0, s.length(), k);
    }

    private int helper(String s, int start, int end, int k) {
        if (end - start < k) {
            return 0;
        }

        int[] freq = new int[26];
        for (int i = start; i < end; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        for (int mid = start; mid < end; mid++) {
            if (freq[s.charAt(mid) - 'a'] < k) {
                int nextStart = mid + 1;
                while (nextStart < end && freq[s.charAt(nextStart) - 'a'] < k) {
                    nextStart++;
                }
                return Math.max(
                    helper(s, start, mid, k),
                    helper(s, nextStart, end, k)
                );
            }
        }

        return end - start;
    }
}