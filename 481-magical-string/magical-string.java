class Solution {
    public int magicalString(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n <= 3) {
            return 1;
        }

        // Extra capacity avoids out-of-bounds writes when a group of length 2 crosses n
        int[] s = new int[n + 2];
        s[0] = 1;
        s[1] = 2;
        s[2] = 2;

        int onesCount = 1; // s[0] is '1'; s[1] and s[2] are '2'
        int groupIdx = 2;  // Read pointer for group lengths
        int writeIdx = 3;  // Write pointer for generated elements

        while (writeIdx < n) {
            int nextVal = (s[writeIdx - 1] == 1) ? 2 : 1;
            int count = s[groupIdx];

            for (int k = 0; k < count && writeIdx < n; k++) {
                s[writeIdx] = nextVal;
                if (nextVal == 1) {
                    onesCount++;
                }
                writeIdx++;
            }

            groupIdx++;
        }

        return onesCount;
    }
}