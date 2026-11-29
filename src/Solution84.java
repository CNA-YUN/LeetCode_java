
import java.util.Stack;

public class Solution84 {
    public int largestRectangleArea(int[] heights) {
        Stack<int[]> s = new Stack<>();
        int mx = 0;
        int n = heights.length;
        int[] h = new int[n + 2];
        h[0] = 0;
        h[n + 1] = 0;
        for (int i = 0; i < n; i++) {
            h[i + 1] = heights[i];
        }
        s.push(new int[] { h[0], 0 });
        for (int i = 1; i < n + 2; i++) {
            if (h[i] >= s.peek()[0]) {
                s.push(new int[] { h[i], i });
                continue;
            }
            while (!s.isEmpty() && h[i] < s.peek()[0]) {
                int[] tmp = s.pop();
                if (tmp[0] > s.peek()[0]) {
                    mx = Math.max(mx, (i - s.peek()[1] - 1) * tmp[0]);
                }
            }
            s.push(new int[] { h[i], i });
        }
        return mx;
    }
}
