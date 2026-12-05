class Solution {
    private static final int[][] DIRS = { {1, 0}, {-1, 0}, {0, 1}, {0, -1} };

    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        if (m <= 2 || n <= 2) {
            return;
        }

        // 1. Mark 'O' connected to top and bottom borders
        for (int c = 0; c < n; c++) {
            if (board[0][c] == 'O') {
                dfs(board, 0, c);
            }
            if (board[m - 1][c] == 'O') {
                dfs(board, m - 1, c);
            }
        }

        // 2. Mark 'O' connected to left and right borders
        for (int r = 0; r < m; r++) {
            if (board[r][0] == 'O') {
                dfs(board, r, 0);
            }
            if (board[r][n - 1] == 'O') {
                dfs(board, r, n - 1);
            }
        }

        // 3. Flip enclosed 'O' to 'X', and restore safe '#' back to 'O'
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == '#') {
                    board[r][c] = 'O';
                }
            }
        }
    }

    private void dfs(char[][] board, int r, int c) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != 'O') {
            return;
        }

        board[r][c] = '#';
        for (int[] d : DIRS) {
            dfs(board, r + d[0], c + d[1]);
        }
    }
}