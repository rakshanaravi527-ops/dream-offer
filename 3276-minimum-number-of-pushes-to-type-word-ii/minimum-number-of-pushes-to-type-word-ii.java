import java.util.Arrays;

class Solution {
    public int minimumPushes(String word) {
        int[] freq = new int[26];
        for (int i = 0; i < word.length(); i++) {
            freq[word.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        int totalPushes = 0;
        int distinctCount = 0;
        for (int i = 25; i >= 0 && freq[i] > 0; i--) {
            int pushesPerOccurrence = (distinctCount / 8) + 1;
            totalPushes += freq[i] * pushesPerOccurrence;
            distinctCount++;
        }

        return totalPushes;
    }
}