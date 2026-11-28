/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isBalanced(TreeNode root) {
        Result result = treeHeight(root);
        return result.isBalance;
    }

    private Result treeHeight(TreeNode root) {
        if (root == null) return new Result(0, true);

        Result left = treeHeight(root.left);
        Result right = treeHeight(root.right);

        boolean isBalance = Math.abs(left.height - right.height) <= 1 && left.isBalance && right.isBalance;
        return new Result(1 + Math.max(left.height, right.height), isBalance);
    }
}

class Result {
    int height;
    boolean isBalance;

    public Result(int height, boolean isBalance) {
        this.height = height;
        this.isBalance = isBalance;
    }
}
