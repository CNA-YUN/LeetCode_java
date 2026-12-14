import java.util.HashMap;
import java.util.Map;

class Solution290 {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (pattern.length() != words.length) {
            return false;
        }

        Map<Character, String> p2w = new HashMap<>();
        Map<String, Character> w2p = new HashMap<>();

        int i = 0, j = 0;
        while (i < pattern.length() && j < words.length) {
            char c = pattern.charAt(i);
            String word = words[j];

            if (p2w.containsKey(c) && !p2w.get(c).equals(word)) {
                return false;
            }

            if (w2p.containsKey(word) && w2p.get(word) != c) {
                return false;
            }

            p2w.put(c, word);
            w2p.put(word, c);

            i++;
            j++;
        }

        return true;
    }
}