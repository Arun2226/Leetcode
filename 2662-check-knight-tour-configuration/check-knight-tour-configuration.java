class Solution {
    public boolean checkValidGrid(int[][] grid) {
         int n = grid.length;

        if (grid[0][0] != 0) return false;

        int[] dr = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] dc = {-1, 1, -2, 2, -2, 2, -1, 1};

        int r = 0, c = 0;

        for (int k = 1; k < n * n; k++) {
            boolean found = false;

            for (int i = 0; i < 8; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                if (nr >= 0 && nr < n &&
                    nc >= 0 && nc < n &&
                    grid[nr][nc] == k) {

                    r = nr;
                    c = nc;
                    found = true;
                    break;
                }
            }

            if (!found) return false;
        }

        return true;
    }
}