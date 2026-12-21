
public class Solution6 {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }
        int i = 0;
        int flag = 1;
        StringBuilder[] res = new StringBuilder[numRows];
        for (int j = 0; j < numRows; j++) {
            res[j] = new StringBuilder();
        }
        for (char c : s.toCharArray()) {
            res[i].append(c);
            i += flag;
            if (i == numRows - 1 || i == 0) {
                flag = -flag;
            }
        }
        StringBuilder ans = new StringBuilder();
        for (StringBuilder tmp : res) {
            ans.append(tmp);
        }
        return ans.toString();
    }
}
