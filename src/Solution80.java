class Solution80 {
    public int removeDuplicates(int[] nums) {
        int k = 0;
        for (int cur = 0; cur < nums.length; cur++) {
            if (k < 2 || nums[cur] != nums[k - 2]) {
                nums[k++] = nums[cur];
            }
        }
        return k;
    }
}