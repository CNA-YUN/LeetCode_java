public class Solution55 {
    public boolean canJump(int[] nums) {
        int i = 0;
        int n = nums.length;
        int maxReach = 0;
        while (i <= maxReach) {
            maxReach = Math.max(maxReach, nums[i] + i);
            if (maxReach >= n - 1) {
                return true;
            }
            i++;
        }
        return false;
    }
}
