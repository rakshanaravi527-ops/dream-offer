
import java.util.Arrays;

class Solution {
    public int maximumProduct(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;

        // Product of three largest numbers
        int product1 = nums[n - 1] * nums[n - 2] * nums[n - 3];

        // Product of two smallest and one largest number
        int product2 = nums[0] * nums[1] * nums[n - 1];

        return Math.max(product1, product2);
    }
}
