
class Solution {

    private int[][] dp;

    private int rows;
    private int cols;

    private int[][] directions = {
        {-1, 0},  // Up
        {1, 0},   // Down
        {0, -1},  // Left
        {0, 1}    // Right
    };

    public int longestIncreasingPath(int[][] matrix) {

        rows = matrix.length;
        cols = matrix[0].length;

        dp = new int[rows][cols];

        int result = 0;

        // Start DFS from every cell
        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                result = Math.max(
                    result,
                    dfs(matrix, i, j)
                );
            }
        }

        return result;
    }

    private int dfs(int[][] matrix, int row, int col) {

        // If already calculated, return cached answer
        if (dp[row][col] != 0) {
            return dp[row][col];
        }

        // Every cell itself contributes length 1
        int maxLength = 1;

        // Explore four directions
        for (int[] dir : directions) {

            int newRow = row + dir[0];
            int newCol = col + dir[1];

            // Check boundaries
            if (newRow < 0 || newRow >= rows ||
                newCol < 0 || newCol >= cols) {
                continue;
            }

            // Move only to a strictly greater value
            if (matrix[newRow][newCol] > matrix[row][col]) {

                int length = 1 + dfs(
                    matrix,
                    newRow,
                    newCol
                );

                maxLength = Math.max(maxLength, length);
            }
        }

        // Store the answer
        dp[row][col] = maxLength;

        return maxLength;
    }
}

