import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<TreeNode> allPossibleFBT(int n) {
        return build(n, new HashMap<>());
    }

    private List<TreeNode> build(int n, Map<Integer, List<TreeNode>> memo) {
        if (memo.containsKey(n)) {
            return memo.get(n);
        }

        List<TreeNode> result = new ArrayList<>();
        if (n % 2 == 0) {
            memo.put(n, result);
            return result;
        }

        if (n == 1) {
            result.add(new TreeNode(0));
            memo.put(n, result);
            return result;
        }

        for (int leftCount = 1; leftCount <= n - 2; leftCount += 2) {
            int rightCount = n - 1 - leftCount;
            List<TreeNode> leftSubtrees = build(leftCount, memo);
            List<TreeNode> rightSubtrees = build(rightCount, memo);

            for (TreeNode left : leftSubtrees) {
                for (TreeNode right : rightSubtrees) {
                    result.add(new TreeNode(0, left, right));
                }
            }
        }

        memo.put(n, result);
        return result;
    }
}