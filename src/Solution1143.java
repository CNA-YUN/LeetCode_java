import java.util.Arrays;

public class Solution1143 {
    public int longestCommonSubsequence(String text1, String text2) {
        char[] a = text1.toCharArray();
        char[] b = text2.toCharArray();
        int[][] dp = new int[a.length][b.length];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        int m = a.length, n = b.length;

        return dfs(dp, m - 1, n - 1, a, b);
    }

    private int dfs(int[][] dp, int i, int j, char[] a, char[] b) {
        if (i < 0 || j < 0) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        if (a[i] == b[j]) {
            dp[i][j] = dfs(dp, i - 1, j - 1, a, b) + 1;
        } else {
            dp[i][j] = Math.max(
                    dfs(dp, i - 1, j, a, b),
                    dfs(dp, i, j - 1, a, b));
        }
        return dp[i][j];
    }
}
