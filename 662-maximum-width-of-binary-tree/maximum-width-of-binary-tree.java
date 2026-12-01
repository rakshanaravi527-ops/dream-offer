class Solution {
    public int widthOfBinaryTree(TreeNode root) {

        Queue<TreeNode> queue = new LinkedList<>();
        Queue<Long> index = new LinkedList<>();

        queue.offer(root);
        index.offer(0L);

        int maxWidth = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();
            long min = index.peek();
            long first = 0, last = 0;

            for (int i = 0; i < size; i++) {

                TreeNode curr = queue.poll();
                long pos = index.poll() - min;

                if (i == 0) {
                    first = pos;
                }

                if (i == size - 1) {
                    last = pos;
                }

                if (curr.left != null) {
                    queue.offer(curr.left);
                    index.offer(2 * pos);
                }

                if (curr.right != null) {
                    queue.offer(curr.right);
                    index.offer(2 * pos + 1);
                }
            }

            maxWidth = Math.max(maxWidth, (int)(last - first + 1));
        }

        return maxWidth;
    }
}