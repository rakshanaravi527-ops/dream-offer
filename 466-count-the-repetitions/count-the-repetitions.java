import java.util.Arrays;

class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        if (n1 == 0) {
            return 0;
        }

        int len1 = s1.length();
        int len2 = s2.length();

        int s1Count = 0; // Number of s1 blocks processed
        int s2Count = 0; // Total complete copies of s2 matched so far
        int j = 0;       // Current character index in s2 to match next

        // Records the state when pointer j is seen right after completing an s1 block
        int[] recallS1 = new int[len2];
        int[] recallS2 = new int[len2];
        Arrays.fill(recallS1, -1);
        Arrays.fill(recallS2, -1);

        while (s1Count < n1) {
            s1Count++;

            for (int i = 0; i < len1; i++) {
                if (s1.charAt(i) == s2.charAt(j)) {
                    j++;
                    if (j == len2) {
                        j = 0;
                        s2Count++;
                    }
                }
            }

            // If we've already reached the end of n1 blocks, stop
            if (s1Count == n1) {
                break;
            }

            // Check if pointer j has been seen at the end of an earlier s1 block
            if (recallS1[j] != -1) {
                int prevS1 = recallS1[j];
                int prevS2 = recallS2[j];

                int s1InCycle = s1Count - prevS1;
                int s2InCycle = s2Count - prevS2;
                int remainingS1 = n1 - s1Count;
                int fullCycles = remainingS1 / s1InCycle;

                s1Count += fullCycles * s1InCycle;
                s2Count += fullCycles * s2InCycle;
            } else {
                recallS1[j] = s1Count;
                recallS2[j] = s2Count;
            }
        }

        return s2Count / n2;
    }
}