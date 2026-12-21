public class Solution12 {
    public String intToRoman(int num) {
        String[] schar = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };
        int[] values = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < 13) {
            if (num / values[i] != 0) {
                sb.append(schar[i]);
                num -= values[i];
            } else {
                i++;
            }
        }
        return sb.toString();
    }
}
