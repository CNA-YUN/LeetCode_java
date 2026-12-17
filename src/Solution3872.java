
class Solution3872 {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        // left[i]：以 nums[i] 结尾的最长等差子数组长度
        left[0] = 1;
        left[1] = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // right[i]：以 nums[i] 开始的最长等差子数组长度
        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        // 替换首元素或者尾元素
        int ans = Math.max(left[n - 2], right[1]) + 1;

        // 枚举替换位置
        for (int i = 1; i < n - 1; i++) {

            // 情况一：只连接左侧或右侧
            int candidate = Math.max(left[i - 1], right[i + 1]) + 1;

            // 情况二：尝试连接左右两侧
            int diff = nums[i + 1] - nums[i - 1];

            if (diff % 2 == 0) {
                int d = diff / 2;

                // 左侧能否继续保持公差 d
                int l = 1;
                if (i >= 2 && nums[i - 1] - nums[i - 2] == d) {
                    l = left[i - 1];
                }

                // 右侧能否继续保持公差 d
                int r = 1;
                if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                    r = right[i + 1];
                }

                candidate = Math.max(candidate, l + r + 1);
            }

            ans = Math.max(ans, candidate);
        }

        return ans;
    }
}
