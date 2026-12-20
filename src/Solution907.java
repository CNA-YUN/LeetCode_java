import java.util.ArrayDeque;
import java.util.Deque;

class Solution907 {
    public int sumSubarrayMins(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];
        for (int i = 0; i < n; i++) {
            // 左边不存在更小元素时，可以一直延伸到数组开头。
            left[i] = i + 1;
            // 右边不存在小于或等于当前元素的元素时，可以一直延伸到数组末尾。
            right[i] = n - i;
        }
        // 右边第一个非严格小于nums[i]的元素,距离为right[i];
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                int id = stack.pop();
                right[id] = i - id;
            }
            stack.push(i);
        }
        stack.clear();
        // 左边第一个严格小于nums[i]的元素,距离为left[i];
        for (int i = n - 1; i > -1; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                int id = stack.pop();
                left[id] = id - i;
            }
            stack.push(i);
        }
        int mod = 1000000007;
        long sum = 0;
        for (int i = 0; i < n; i++) {
            // Java 会先执行 int 类型的乘法，最后才将结果转换为 long。
            sum += (long) arr[i] * left[i] * right[i];
        }
        return (int) (sum % mod);
    }
}