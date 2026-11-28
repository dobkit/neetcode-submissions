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
    public int diameterOfBinaryTree(TreeNode root) {
        Result result = calResult(root);
        return result.diameter;
    }

    public Result calResult(TreeNode root) {
        if (root == null) return new Result(0, 0);

        Result left = calResult(root.left);
        Result right = calResult(root.right);
        int dR = left.height + right.height;

        return new Result(1 + Math.max(left.height, right.height), Math.max(dR, Math.max(left.diameter, right.diameter)));

    }
}

class Result {
    int height;
    int diameter;

    Result(int height, int diameter){
        this.height = height;
        this.diameter = diameter;
    }
}
