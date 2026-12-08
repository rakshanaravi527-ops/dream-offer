import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    private int atMost(int[] nums, int maxDistinct) {
        if (maxDistinct <= 0) {
            return 0;
        }

        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int distinct = 0;
        int count = 0;

        for (int right = 0; right < nums.length; right++) {
            int val = nums[right];
            int currentCount = freq.getOrDefault(val, 0);
            if (currentCount == 0) {
                distinct++;
            }
            freq.put(val, currentCount + 1);

            while (distinct > maxDistinct) {
                int leftVal = nums[left];
                int leftCount = freq.get(leftVal) - 1;
                if (leftCount == 0) {
                    freq.remove(leftVal);
                    distinct--;
                } else {
                    freq.put(leftVal, leftCount);
                }
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}