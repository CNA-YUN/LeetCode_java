import java.util.Arrays;

public class Solution72 {
    public int minDistance(String word1, String word2) {
        char[] a = word1.toCharArray();
        char[] b = word2.toCharArray();
        int m = a.length, n = b.length;
        int[][] dp = new int[m][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return dfs(dp, m - 1, n - 1, a, b);
    }

    private int dfs(int[][] memo, int i, int j, char[] a, char[] b) {
        if (i < 0) {
            return j + 1;
        }
        if (j < 0) {
            return i + 1;
        }
        if (memo[i][j] != -1) {
            return memo[i][j];
        }
        if (a[i] == b[j]) {
            memo[i][j] = dfs(memo, i - 1, j - 1, a, b);
            return memo[i][j];
        } else {
            memo[i][j] = Math.min(Math.min(dfs(memo, i, j - 1, a, b), dfs(memo, i - 1, j, a, b)),
                    dfs(memo, i - 1, j - 1, a, b)) + 1;
        }
        return memo[i][j];
    }
}
