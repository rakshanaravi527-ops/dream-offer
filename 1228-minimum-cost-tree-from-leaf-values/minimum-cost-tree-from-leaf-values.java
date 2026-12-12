import java.util.*;

class Solution {
    public int mctFromLeafValues(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        int ans = 0;

        for (int num : arr) {
            while (!stack.isEmpty() && stack.peek() <= num) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? Integer.MAX_VALUE : stack.peek();
                ans += mid * Math.min(left, num);
            }
            stack.push(num);
        }

        while (stack.size() > 1) {
            int mid = stack.pop();
            ans += mid * stack.peek();
        }

        return ans;
    }
}