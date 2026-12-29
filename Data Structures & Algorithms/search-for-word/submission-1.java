
class Solution {

    public boolean exist(char[][] board, String word) {

        int rows = board.length;
        int cols = board[0].length;

        boolean[][] visited = new boolean[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                if (board[row][col] == word.charAt(0)) {

                    if (dfs(board, word, row, col, 0, visited)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private boolean dfs(
        char[][] board,
        String word,
        int row,
        int col,
        int index,
        boolean[][] visited
    ) {

        // Successful base case
        if (index == word.length()) {
            return true;
        }

        // Failure conditions
        if (
            row < 0 ||
            row >= board.length ||
            col < 0 ||
            col >= board[0].length ||
            visited[row][col] ||
            board[row][col] != word.charAt(index)
        ) {
            return false;
        }

        // CHOOSE
        visited[row][col] = true;

        // EXPLORE
        boolean found =
            dfs(board, word, row + 1, col, index + 1, visited) ||
            dfs(board, word, row - 1, col, index + 1, visited) ||
            dfs(board, word, row, col + 1, index + 1, visited) ||
            dfs(board, word, row, col - 1, index + 1, visited);

        // UNCHOOSE (Backtracking)
        visited[row][col] = false;

        return found;
    }
}
