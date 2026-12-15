import java.util.ArrayList;
import java.util.List;

public class Solution228 {
    public List<String> summaryRanges(int[] nums) {
        List<String> ans = new ArrayList<>();
        int n = nums.length;
        if (n == 0) {
            return ans;
        }
        int s = nums[0], e = nums[0];
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] + 1 == nums[i]) {
                e = nums[i];
            } else {
                ans.add(f(s, e));
                s = nums[i];
                e = nums[i];
            }
        }
        ans.add(f(s, e));
        return ans;
    }

    private String f(int start, int end) {
        StringBuilder sb = new StringBuilder();
        if (start == end) {
            sb.append(end);
        } else {
            sb.append(start);
            sb.append("->");
            sb.append(end);
        }
        return sb.toString();
    }

}
