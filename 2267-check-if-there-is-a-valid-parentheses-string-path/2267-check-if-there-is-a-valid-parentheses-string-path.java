
class Solution {
    public boolean hasValidPath(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        if ((m + n - 1) % 2 != 0) {
            return false;
        }

        if (grid[0][0] == ')' || grid[m - 1][n - 1] == '(') {
            return false;
        }

        boolean[][][] dp = new boolean[m][n][m + n + 1];

        dp[0][0][1] = true;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (i == 0 && j == 0) continue;

                int remaining = (m - 1 - i) + (n - 1 - j);

                for (int b = 0; b <= m + n; b++) {

                    if (i > 0 && dp[i - 1][j][b]) {
                        int next = grid[i][j] == '(' ? b + 1 : b - 1;

                        if (next >= 0 && next <= remaining) {
                            dp[i][j][next] = true;
                        }
                    }

                    if (j > 0 && dp[i][j - 1][b]) {
                        int next = grid[i][j] == '(' ? b + 1 : b - 1;

                        if (next >= 0 && next <= remaining) {
                            dp[i][j][next] = true;
                        }
                    }
                }
            }
        }

        return dp[m - 1][n - 1][0];
    }
}
