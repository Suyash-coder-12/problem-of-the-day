class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if (m < 2 || n < 3) {
            return 0;
        }

        int total = 0;
        int[] prev = new int[n];
        int[] curr = new int[n];

        // Pass 1: Count upright pyramids (bottom-up)
        System.arraycopy(grid[m - 1], 0, prev, 0, n);
        for (int r = m - 2; r >= 0; r--) {
            curr[0] = grid[r][0];
            curr[n - 1] = grid[r][n - 1];
            for (int c = 1; c < n - 1; c++) {
                if (grid[r][c] == 1) {
                    int h = 1 + Math.min(prev[c], Math.min(prev[c - 1], prev[c + 1]));
                    curr[c] = h;
                    total += h - 1;
                } else {
                    curr[c] = 0;
                }
            }
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        // Pass 2: Count inverse pyramids (top-down)
        System.arraycopy(grid[0], 0, prev, 0, n);
        for (int r = 1; r < m; r++) {
            curr[0] = grid[r][0];
            curr[n - 1] = grid[r][n - 1];
            for (int c = 1; c < n - 1; c++) {
                if (grid[r][c] == 1) {
                    int h = 1 + Math.min(prev[c], Math.min(prev[c - 1], prev[c + 1]));
                    curr[c] = h;
                    total += h - 1;
                } else {
                    curr[c] = 0;
                }
            }
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return total;
    }
}