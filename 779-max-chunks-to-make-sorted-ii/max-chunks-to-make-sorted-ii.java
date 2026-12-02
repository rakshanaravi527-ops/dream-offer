
class Solution {
    public int maxChunksToSorted(int[] arr) {
        int n = arr.length;

        int[] suffixMin = new int[n + 1];
        suffixMin[n] = Integer.MAX_VALUE;

        for (int i = n - 1; i >= 0; i--) {
            suffixMin[i] = Math.min(arr[i], suffixMin[i + 1]);
        }

        int max = 0;
        int chunks = 0;

        for (int i = 0; i < n; i++) {
            max = Math.max(max, arr[i]);

            if (max <= suffixMin[i + 1]) {
                chunks++;
            }
        }

        return chunks;
    }
}
