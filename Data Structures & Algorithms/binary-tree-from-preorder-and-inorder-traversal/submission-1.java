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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder.length == 0) return null;
        int inStart = 0;
        int inEnd = preorder.length - 1;
        int preStart = 0;
        Map<Integer, Integer> inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        return buildTree(preorder, inorderMap, preStart, inStart, inEnd);
    }

    private TreeNode buildTree(int[] preorder, 
                                Map<Integer, Integer> inorderMap, 
                                int preStart, 
                                int inStart, 
                                int inEnd) {
        if (inStart > inEnd) return null;
        int rootVal = preorder[preStart];
        int rootIndex = inorderMap.get(rootVal);
        int leftSize = rootIndex - inStart;
        TreeNode root = new TreeNode(rootVal);
        root.left = buildTree(preorder, inorderMap, preStart + 1, inStart, rootIndex - 1);
        root.right = buildTree(preorder, inorderMap, preStart + leftSize + 1, rootIndex + 1, inEnd);
        return root;
    }
}
