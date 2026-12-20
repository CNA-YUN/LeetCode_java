
import java.util.*;

class Solution2104 {
    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    // 计算所有子数组最大值之和
    private long sumMax(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        // 左边第一个严格大于 nums[i] 的位置
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() &&
                    nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }

        stack.clear();

        // 右边第一个大于等于 nums[i] 的位置
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() &&
                    nums[stack.peek()] < nums[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) nums[i] * left[i] * right[i];
        }
        return sum;
    }

    // 计算所有子数组最小值之和
    private long sumMin(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        // 左边第一个严格小于 nums[i] 的位置
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() &&
                    nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }

        stack.clear();

        // 右边第一个小于等于 nums[i] 的位置
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() &&
                    nums[stack.peek()] > nums[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) nums[i] * left[i] * right[i];
        }
        return sum;
    }
}
