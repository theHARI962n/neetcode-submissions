// optimized solution
class Solution {

    public List<List<String>> solveNQueens(int n) {

        List<List<String>> result = new ArrayList<>();

        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        boolean[] cols = new boolean[n];

        boolean[] diagonal1 = new boolean[2 * n - 1];

        boolean[] diagonal2 = new boolean[2 * n - 1];

        backtrack(0, board, result, cols, diagonal1, diagonal2, n);

        return result;
    }

    private void backtrack(
        int row,
        char[][] board,
        List<List<String>> result,
        boolean[] cols,
        boolean[] diagonal1,
        boolean[] diagonal2,
        int n
    ) {

        // All queens placed
        if (row == n) {

            List<String> solution = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                solution.add(new String(board[i]));
            }

            result.add(solution);
            return;
        }

        // Try every column
        for (int col = 0; col < n; col++) {

            int d1 = row - col + n - 1;
            int d2 = row + col;

            // Check column and both diagonals
            if (cols[col] || diagonal1[d1] || diagonal2[d2]) {
                continue;
            }

            // CHOOSE
            board[row][col] = 'Q';

            cols[col] = true;
            diagonal1[d1] = true;
            diagonal2[d2] = true;

            // EXPLORE
            backtrack(
                row + 1,
                board,
                result,
                cols,
                diagonal1,
                diagonal2,
                n
            );

            // UNDO
            board[row][col] = '.';

            cols[col] = false;
            diagonal1[d1] = false;
            diagonal2[d2] = false;
        }
    }
}