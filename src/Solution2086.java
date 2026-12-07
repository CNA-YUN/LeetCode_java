public class Solution2086 {
    public int minimumBuckets(String hamsters) {
        char[] carr = hamsters.toCharArray();
        int n = carr.length;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (carr[i] != 'H')
                continue;
            // 左侧已经放过水桶，这只 H 已被投喂
            if (i > 0 && carr[i - 1] == 'B')
                continue;

            // 优先在右侧放桶，可顺带覆盖下一只 H
            if (i + 1 < n && carr[i + 1] == '.') {
                carr[i + 1] = 'B';
                ans++;
            } else if (i > 0 && carr[i - 1] == '.') {
                // 右侧不行，退而放左侧
                carr[i - 1] = 'B';
                ans++;
            } else {
                // 两侧都无可放置位置
                return -1;
            }
        }
        return ans;
    }
}
