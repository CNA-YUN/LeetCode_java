import java.util.ArrayList;
import java.util.List;

public class Solution1992 {
    int minRow, minCol, maxRow, maxCol;

    public int[][] findFarmland(int[][] land) {
        List<int[]> ans = new ArrayList<>();
        int m = land.length;
        int n = land[0].length;
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                if (land[row][col] == 1) {
                    minRow = row;
                    minCol = col;
                    maxRow = row;
                    maxCol = col;
                    land[row][col] = -1;
                    dfs(row - 1, col, land);
                    dfs(row + 1, col, land);
                    dfs(row, col - 1, land);
                    dfs(row, col + 1, land);
                    ans.add(new int[] { minRow, minCol, maxRow, maxCol });
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }

    private void dfs(int r, int c, int[][] land) {
        int m = land.length;
        int n = land[0].length;
        if (r < 0 || r >= m || c < 0 || c >= n) {
            return;
        }
        if (land[r][c] != 1) {
            return;
        }
        land[r][c] = -1;
        minRow = Math.min(minRow, r);
        minCol = Math.min(minCol, c);
        maxRow = Math.max(maxRow, r);
        maxCol = Math.max(maxCol, c);
        dfs(r - 1, c, land);
        dfs(r + 1, c, land);
        dfs(r, c - 1, land);
        dfs(r, c + 1, land);
    }
}
