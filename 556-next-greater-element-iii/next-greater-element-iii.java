class Solution {
    public int nextGreaterElement(int n) {
        char[] digits = Integer.toString(n).toCharArray();
        int len = digits.length;

        // 1. Find the rightmost index i where digits[i] < digits[i + 1]
        int i = len - 2;
        while (i >= 0 && digits[i] >= digits[i + 1]) {
            i--;
        }

        // If no such index exists, digits are in non-increasing order
        if (i < 0) {
            return -1;
        }

        // 2. Find the rightmost index j > i such that digits[j] > digits[i]
        int j = len - 1;
        while (j > i && digits[j] <= digits[i]) {
            j--;
        }

        // 3. Swap pivot and successor
        swap(digits, i, j);

        // 4. Reverse the suffix after index i to get the smallest greater permutation
        reverse(digits, i + 1, len - 1);

        // 5. Ensure the result fits within a 32-bit signed integer
        long result = Long.parseLong(new String(digits));
        return result > Integer.MAX_VALUE ? -1 : (int) result;
    }

    private void swap(char[] arr, int left, int right) {
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }

    private void reverse(char[] arr, int left, int right) {
        while (left < right) {
            swap(arr, left, right);
            left++;
            right--;
        }
    }
}