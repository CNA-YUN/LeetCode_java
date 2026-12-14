class Solution202 {
    public boolean isHappy(int n) {
        int slow = n;
        int fast = getNext(n);
        while (fast != 1 && slow != fast) {
            slow = getNext(slow);
            fast = getNext(getNext(fast));
        }
        return fast == 1;
    }

    private int getNext(int n) {
        int x = n;
        int res = 0;
        while (x != 0) {
            int tmp = x % 10;
            res += tmp * tmp;
            x /= 10;
        }
        return res;
    }
}