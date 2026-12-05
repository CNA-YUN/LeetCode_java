/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode() {}
 * TreeNode(int val) { this.val = val; }
 * TreeNode(int val, TreeNode left, TreeNode right) {
 * this.val = val;
 * this.left = left;
 * this.right = right;
 * }
 * }
 */
class Solution124 {
    private int ans = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left_val = dfs(root.left);
        int right_val = dfs(root.right);
        if (left_val < 0)
            left_val = 0;
        if (right_val < 0)
            right_val = 0;
        int a = left_val + right_val + root.val;
        int b = Math.max(right_val, left_val) + root.val;
        ans = Math.max(ans, Math.max(a, b));
        return b;
    }
}