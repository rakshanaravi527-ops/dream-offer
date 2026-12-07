import java.util.List;

class Solution {
    public String findLongestWord(String s, List<String> dictionary) {
        String best = "";

        for (String word : dictionary) {
            if (!isSubsequence(word, s)) {
                continue;
            }

            if (word.length() > best.length() ||
                (word.length() == best.length() && word.compareTo(best) < 0)) {
                best = word;
            }
        }

        return best;
    }

    private boolean isSubsequence(String word, String s) {
        if (word.length() > s.length()) {
            return false;
        }

        int i = 0; // pointer in s
        int j = 0; // pointer in word

        while (i < s.length() && j < word.length()) {
            if (s.charAt(i) == word.charAt(j)) {
                j++;
            }
            i++;
        }

        return j == word.length();
    }
}