public class Solution2301 {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        if (s.length() < sub.length()) {
            return false;
        }
        boolean[][] map = new boolean[128][128];
        for (int i = 0; i < 128; i++) {
            map[i][i] = true;
        }
        for (char[] pair : mappings) {
            map[pair[0]][pair[1]] = true;
        }
        int len = sub.length();
        int left = 0;
        for (int right = 0; right < s.length(); right++) {

            if (right - left + 1 < len) {
                continue;
            }
            boolean flag = true;
            for (int i = 0; i < len; i++) {
                if (!map[sub.charAt(i)][s.charAt(left + i)]) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                return true;
            }
            left++;
        }
        return false;
    }
}
