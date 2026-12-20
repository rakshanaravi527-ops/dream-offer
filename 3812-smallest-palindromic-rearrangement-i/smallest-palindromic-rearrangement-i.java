class Solution {
    public String smallestPalindrome(String s) {
        int n = s.length();
        int half = n / 2;
        int[] freq = new int[26];

        // Count characters in the first half only
        for (int i = 0; i < half; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        char[] res = new char[n];
        int left = 0;
        int right = n - 1;

        // Fill both halves symmetrically in alphabetical order
        for (int i = 0; i < 26; i++) {
            char ch = (char) ('a' + i);
            while (freq[i]-- > 0) {
                res[left++] = ch;
                res[right--] = ch;
            }
        }

        // If length is odd, keep the middle character
        if (n % 2 == 1) {
            res[half] = s.charAt(half);
        }

        return new String(res);
    }
}