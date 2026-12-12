public class Solution125 {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int left = 0, right = n - 1;
        while (left < right) {
            // 找到左半符合要求的字符
            while (left < right && !check(s.charAt(left))) {
                left++;
            }
            // 找到右半符合要求的字符
            while (left < right && !check(s.charAt(right))) {
                right--;
            }
            if (left < right && Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private boolean check(char c) {
        if ('A' <= c && c <= 'Z') {
            return true;
        } else if ('a' <= c && c <= 'z') {
            return true;
        } else if ('0' <= c && c <= '9') {
            return true;
        } else {
            return false;
        }
    }
}
