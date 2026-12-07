import java.util.Arrays;

class Solution {
    public int findPairs(int[] nums, int k) {
        if (k < 0) {
            return 0;
        }

        Arrays.sort(nums);
        int n = nums.length;
        int left = 0;
        int right = 1;
        int count = 0;

        while (left < n && right < n) {
            if (left == right || (long) nums[right] - nums[left] < k) {
                right++;
            } else if ((long) nums[right] - nums[left] > k) {
                left++;
            } else {
                count++;
                left++;
                right++;

                // Skip duplicate values for left and right so each unique pair is counted once
                while (left < n && nums[left] == nums[left - 1]) {
                    left++;
                }
                while (right < n && nums[right] == nums[right - 1]) {
                    right++;
                }
            }
        }

        return count;
    }
}