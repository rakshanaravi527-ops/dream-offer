class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int len1 = s1.length();
        int len2 = s2.length();

        if (len1 > len2) {
            return false;
        }

        int[] s1Count = new int[26];
        int[] windowCount = new int[26];

        for (int i = 0; i < len1; i++) {
            s1Count[s1.charAt(i) - 'a']++;
            windowCount[s2.charAt(i) - 'a']++;
        }

        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (s1Count[i] == windowCount[i]) {
                matches++;
            }
        }

        if (matches == 26) {
            return true;
        }

        for (int right = len1; right < len2; right++) {
            int inIdx = s2.charAt(right) - 'a';
            if (windowCount[inIdx] == s1Count[inIdx]) {
                matches--;
            }
            windowCount[inIdx]++;
            if (windowCount[inIdx] == s1Count[inIdx]) {
                matches++;
            }

            int outIdx = s2.charAt(right - len1) - 'a';
            if (windowCount[outIdx] == s1Count[outIdx]) {
                matches--;
            }
            windowCount[outIdx]--;
            if (windowCount[outIdx] == s1Count[outIdx]) {
                matches++;
            }

            if (matches == 26) {
                return true;
            }
        }

        return false;
    }
}