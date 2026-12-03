import java.util.HashMap;
import java.util.Map;

public class Solution76 {
    public String minWindow(String s, String t) {
        Map<Character, Integer> need = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();
        int n = s.length();
        int start = 0;
        int left = 0;
        int ans = Integer.MAX_VALUE;
        int valid = 0;
        for (char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }
        for (int right = 0; right < n; right++) {
            char c = s.charAt(right);
            if (need.containsKey(c)) {
                window.put(c, window.getOrDefault(c, 0) + 1);
                if (window.get(c).equals(need.get(c))) {
                    valid++;
                }
            }
            while (valid == need.size()) {
                if (right - left + 1 < ans) {
                    ans = right - left + 1;
                    start = left;
                }
                char out = s.charAt(left);
                left++;
                if (need.containsKey(out)) {
                    if (window.get(out) == 1) {
                        window.remove(out);
                    } else {
                        window.put(out, window.get(out) - 1);
                    }
                    if (!window.containsKey(out) || window.get(out) < need.get(out)) {
                        valid--;
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? "" : s.substring(start, start + ans);
    }
}
