import java.util.*;

class Solution {
    public int longestWPI(int[] hours) {
        int n = hours.length;
        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int val = (hours[i] > 8) ? 1 : -1;
            prefix[i + 1] = prefix[i] + val;
        }

        Deque<Integer> stack = new ArrayDeque<>();
        // Candidate left indices with strictly decreasing prefix values
        for (int i = 0; i <= n; i++) {
            if (stack.isEmpty() || prefix[i] < prefix[stack.peek()]) {
                stack.push(i);
            }
        }

        int maxLen = 0;
        // Scan from right to left to find the longest valid interval [i, j)
        for (int j = n; j >= 0; j--) {
            while (!stack.isEmpty() && prefix[j] > prefix[stack.peek()]) {
                int i = stack.pop();
                maxLen = Math.max(maxLen, j - i);
            }
        }

        return maxLen;
    }
}