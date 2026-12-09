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
    int maxSum;
    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;
        int rootSum = processMaxSum(root);
        return maxSum;
    }

    private int processMaxSum(TreeNode root) {
        if (root == null) return 0;
        int leftSum = Math.max(processMaxSum(root.left), 0);
        int rightSum = Math.max(processMaxSum(root.right), 0);
        int currentSum = root.val + leftSum + rightSum;
        maxSum = Math.max(maxSum, currentSum);
        return root.val + Math.max(leftSum, rightSum);
    }
}
