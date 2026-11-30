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
    public int goodNodes(TreeNode root) {
        return traverseRoot(root, Integer.MIN_VALUE);
    }

    private int traverseRoot(TreeNode root, int curMax) {
        if (root == null) return 0;
        if (root.val >= curMax) {
            return 1 + traverseRoot(root.left, root.val) + traverseRoot(root.right, root.val);
        }
        return traverseRoot(root.left, curMax) + traverseRoot(root.right, curMax);
    }
}
