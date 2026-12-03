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
    public int kthSmallest(TreeNode root, int k) {
        ResNode targetNode = preOrderLastIdx(root, 0, k);
        return targetNode.val;
    }

    public ResNode preOrderLastIdx(TreeNode root, int curIdx, int k) {
        if (root == null) return new ResNode(-1, curIdx);
        ResNode leftNode = preOrderLastIdx(root.left, curIdx, k);
        if (leftNode.curIdx == k) return leftNode;
        int rootIdx = leftNode.curIdx + 1;
        if (rootIdx == k) return new ResNode(root.val, rootIdx);
        return preOrderLastIdx(root.right, rootIdx, k);
    }
}

class ResNode {
    int val;
    int curIdx;

    public ResNode (int val, int curIdx) {
        this.val = val;
        this.curIdx = curIdx;
    }
}
