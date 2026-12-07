class Solution {
    public int countBinarySubstrings(String s) {
        int prevRun = 0;
        int currRun = 1;
        int total = 0;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                currRun++;
            } else {
                total += Math.min(prevRun, currRun);
                prevRun = currRun;
                currRun = 1;
            }
        }

        total += Math.min(prevRun, currRun);
        return total;
    }
}