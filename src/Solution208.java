public class Solution208 {
    class TriNode {
        boolean isEnd;
        TriNode[] next;

        TriNode() {
            isEnd = false;
            next = new TriNode[26];
        }
    }

    private TriNode root;

    public Solution208() {
        root = new TriNode();
    }

    public void insert(String word) {
        TriNode cur = root;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            if (cur.next[index] == null) {
                cur.next[index] = new TriNode();
            }
            cur = cur.next[index];
        }
        cur.isEnd = true;
    }

    public boolean search(String word) {
        TriNode cur = root;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (cur.next[c - 'a'] != null) {
                cur = cur.next[c - 'a'];
            } else {
                return false;
            }
        }
        return cur.isEnd;
    }

    public boolean startsWith(String prefix) {
        TriNode cur = root;
        for (int i = 0; i < prefix.length(); i++) {
            char c = prefix.charAt(i);
            if (cur.next[c - 'a'] == null) {
                return false;
            }
            cur = cur.next[c - 'a'];
        }
        return true;
    }
}
