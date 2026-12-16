import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

class Solution {
    public int[] getBiggestThree(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        Set<Integer> seen = new HashSet<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                // Area 0 rhombus (single cell)
                addSum(grid[r][c], minHeap, seen);

                // Rhombuses with top corner at (r, c) and side length k >= 1
                for (int k = 1; r + 2 * k < m && c - k >= 0 && c + k < n; k++) {
                    int sum = 0;
                    for (int i = 0; i < k; i++) {
                        sum += grid[r + i][c + i];                 // Top -> Right
                        sum += grid[r + k + i][c + k - i];         // Right -> Bottom
                        sum += grid[r + 2 * k - i][c - i];         // Bottom -> Left
                        sum += grid[r + k - i][c - k + i];         // Left -> Top
                    }
                    addSum(sum, minHeap, seen);
                }
            }
        }

        int[] result = new int[minHeap.size()];
        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = minHeap.poll();
        }
        return result;
    }

    private void addSum(int sum, PriorityQueue<Integer> minHeap, Set<Integer> seen) {
        if (!seen.add(sum)) {
            return;
        }
        minHeap.offer(sum);
        if (minHeap.size() > 3) {
            minHeap.poll();
        }
    }
}