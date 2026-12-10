
import java.util.*;

class Solution2295 {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();

        // 建立元素值与下标的映射
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // 执行替换操作
        for (int[] pair : operations) {
            int oldVal = pair[0];
            int newVal = pair[1];

            // 找到旧值对应的下标
            int pos = map.get(oldVal);

            // 删除旧值，记录新值对应的下标
            map.remove(oldVal);
            map.put(newVal, pos);
        }

        // 根据映射关系更新数组
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            nums[entry.getValue()] = entry.getKey();
        }

        return nums;
    }
}
