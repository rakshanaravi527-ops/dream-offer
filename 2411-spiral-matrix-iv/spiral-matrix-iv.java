
class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {

        int[][] ans = new int[m][n];

        for (int i = 0; i < m; i++) {
            Arrays.fill(ans[i], -1);
        }

        int top = 0, bottom = m - 1;
        int left = 0, right = n - 1;

        while (head != null) {

            // Left to Right
            for (int i = left; i <= right && head != null; i++) {
                ans[top][i] = head.val;
                head = head.next;
            }
            top++;

            // Top to Bottom
            for (int i = top; i <= bottom && head != null; i++) {
                ans[i][right] = head.val;
                head = head.next;
            }
            right--;

            // Right to Left
            for (int i = right; i >= left && head != null; i--) {
                ans[bottom][i] = head.val;
                head = head.next;
            }
            bottom--;

            // Bottom to Top
            for (int i = bottom; i >= top && head != null; i--) {
                ans[i][left] = head.val;
                head = head.next;
            }
            left++;
        }

        return ans;
    }
}
