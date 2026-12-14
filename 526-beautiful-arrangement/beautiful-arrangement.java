class Solution {
    public int countArrangement(int n) {
        boolean[] visited = new boolean[n + 1];
        return backtrack(n, 1, visited);
    }

    private int backtrack(int n, int pos, boolean[] visited) {
        if (pos > n) {
            return 1;
        }

        int count = 0;
        for (int num = 1; num <= n; num++) {
            if (!visited[num] && (num % pos == 0 || pos % num == 0)) {
                visited[num] = true;
                count += backtrack(n, pos + 1, visited);
                visited[num] = false;
            }
        }

        return count;
    }
}