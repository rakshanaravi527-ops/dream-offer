class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int minVal = Integer.MAX_VALUE;
        int maxVal = Integer.MIN_VALUE;

        // Find smallest element out of order (from left to right)
        for (int i = 1; i < n; i++) {
            if (nums[i] < nums[i - 1]) {
                minVal = Math.min(minVal, nums[i]);
            }
        }

        // Find largest element out of order (from right to left)
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] > nums[i + 1]) {
                maxVal = Math.max(maxVal, nums[i]);
            }
        }

        // Array is already sorted in non-decreasing order
        if (minVal == Integer.MAX_VALUE) {
            return 0;
        }

        int left = 0;
        while (left < n && nums[left] <= minVal) {
            left++;
        }

        int right = n - 1;
        while (right >= 0 && nums[right] >= maxVal) {
            right--;
        }

        return right - left + 1;
    }
}