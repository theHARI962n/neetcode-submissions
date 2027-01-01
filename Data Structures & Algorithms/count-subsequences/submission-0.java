//top down approach 

class Solution {

    private int[][] dp;

    public int numDistinct(String s, String t) {

        dp = new int[s.length() + 1][t.length() + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return dfs(s, t, 0, 0);
    }

    private int dfs(String s, String t, int i, int j) {

        // Target completely matched
        if (j == t.length()) {
            return 1;
        }

        // Source exhausted
        if (i == s.length()) {
            return 0;
        }

        // Already calculated
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        // Option 1: Skip current character
        int ways = dfs(s, t, i + 1, j);

        // Option 2: Match current character
        if (s.charAt(i) == t.charAt(j)) {

            ways += dfs(s, t, i + 1, j + 1);
        }

        dp[i][j] = ways;

        return ways;
    }
}

