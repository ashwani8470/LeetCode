
import java.util.*;

class Solution {
    public boolean hasValidPath(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dirs = {
            {-1, 0},  // Up
            {0, 1},   // Right
            {1, 0},   // Down
            {0, -1}   // Left
        };

        int[][] streets = {
            {},
            {1, 3},  // Type 1: Right, Left
            {0, 2},  // Type 2: Up, Down
            {2, 3},  // Type 3: Down, Left
            {1, 2},  // Type 4: Right, Down
            {0, 3},  // Type 5: Up, Left
            {0, 1}   // Type 6: Up, Right
        };

        boolean[][] visited = new boolean[m][n];

        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{0, 0});
        visited[0][0] = true;

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];

            if (r == m - 1 && c == n - 1) {
                return true;
            }

            for (int d : streets[grid[r][c]]) {

                int nr = r + dirs[d][0];
                int nc = c + dirs[d][1];

                if (nr < 0 || nc < 0 || nr >= m || nc >= n) {
                    continue;
                }

                if (visited[nr][nc]) {
                    continue;
                }

                int opposite = (d + 2) % 4;

                boolean connected = false;

                for (int nd : streets[grid[nr][nc]]) {
                    if (nd == opposite) {
                        connected = true;
                        break;
                    }
                }

                if (connected) {
                    visited[nr][nc] = true;
                    q.offer(new int[]{nr, nc});
                }
            }
        }

        return false;
    }
}
