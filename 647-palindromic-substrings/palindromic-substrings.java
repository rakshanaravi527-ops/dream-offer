class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            // Odd-length palindromes centered at i
            count += expandAroundCenter(s, i, i);
            // Even-length palindromes centered between i and i + 1
            count += expandAroundCenter(s, i, i + 1);
        }

        return count;
    }

    private int expandAroundCenter(String s, int left, int right) {
        int palindromes = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            palindromes++;
            left--;
            right++;
        }
        return palindromes;
    }
}