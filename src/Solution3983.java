import java.util.Arrays;

class Solution3983 {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();

        if (m > n)
            return false;

        int[] pre = new int[m + 1];
        int[] end = new int[m + 1];

        Arrays.fill(pre, n);
        Arrays.fill(end, -1);

        pre[0] = -1;
        end[m] = n;

        // 正向匹配
        int j = 0;
        for (int i = 0; i < m; i++) {
            while (j < n && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == n)
                break;

            pre[i + 1] = j++;
        }

        // 反向匹配
        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0)
                break;

            end[i] = j--;
        }

        // 枚举替换位置
        for (int i = 0; i < m; i++) {
            if (pre[i] + 1 < end[i + 1]) {
                return true;
            }
        }

        return false;
    }
}