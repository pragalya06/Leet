class Solution {
    void dfs(int[][] grid, int r, int c, int time, int[][] dist) {

        int m = grid.length;
        int n = grid[0].length;

        if(r < 0 || c < 0 || r >= m || c >= n)
            return;

        if(grid[r][c] == 0)
            return;

        if(dist[r][c] <= time)
            return;

        dist[r][c] = time;

        dfs(grid, r+1, c, time+1, dist);
        dfs(grid, r-1, c, time+1, dist);
        dfs(grid, r, c+1, time+1, dist);
        dfs(grid, r, c-1, time+1, dist);
    }

    public int orangesRotting(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dist = new int[m][n];

        for(int i = 0; i < m; i++)
            java.util.Arrays.fill(dist[i], Integer.MAX_VALUE);

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 2) {
                    dfs(grid, i, j, 0, dist);
                }
            }
        }

        int ans = 0;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(grid[i][j] == 1) {
                    if(dist[i][j] == Integer.MAX_VALUE)
                        return -1;

                    ans = Math.max(ans, dist[i][j]);
                }
            }
        }

        return ans;
    }
}