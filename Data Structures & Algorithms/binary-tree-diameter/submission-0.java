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
    private int maxDiameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        treeHeight(root);
        return maxDiameter;
    }
    public int treeHeight(TreeNode root) {
        int left = root.left != null ? 1 + treeHeight(root.left) : 0;
        int right = root.right != null ? 1 + treeHeight(root.right) : 0;
        maxDiameter = Math.max(maxDiameter, left + right);
        return Math.max(left, right);
    }
}
