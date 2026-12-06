class Solution {
    public char kthCharacter(int k) {
        if (k == 1) {
            return 'a';
        }

        int len = 1;
        while (len < k) {
            len <<= 1;
        }

        int half = len / 2;
        if (k <= half) {
            return kthCharacter(k);
        }

        char ch = kthCharacter(k - half);
        return ch == 'z' ? 'a' : (char) (ch + 1);
    }
}