import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> groups = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                // Check if (r, c) is the top-left corner of a farmland rectangle
                if (land[r][c] == 1
                        && (r == 0 || land[r - 1][c] == 0)
                        && (c == 0 || land[r][c - 1] == 0)) {

                    int r2 = r;
                    while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                        r2++;
                    }

                    int c2 = c;
                    while (c2 + 1 < n && land[r][c2 + 1] == 1) {
                        c2++;
                    }

                    groups.add(new int[]{r, c, r2, c2});
                    c = c2; // Skip remaining columns of this rectangle on row r
                }
            }
        }

        return groups.toArray(new int[groups.size()][]);
    }
}