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
    private Map<Integer, Integer> inIdxMap;
    // preorderIndex for increasing index of preorder root index
    private int preorderIndex;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // pre: root - left - right
        // in:  left - root - right

        if (preorder.length == 0) return null;
        // left and right for inorder index
        int left = 0; // left index
        int right = preorder.length - 1; // right index
        preorderIndex = 0;

        // build hashmap to store preorder element index (for quickly searching)
        inIdxMap = new HashMap<Integer, Integer>();
        for (int i = 0; i <= right; i++) {
            inIdxMap.put(inorder[i], i);
        }

        TreeNode rootNode = processRoot(preorder, left, right);
        return rootNode;
    }

    private TreeNode processRoot(int[] preorder, int left, int right) {
        if (left > right) return null;

        int rootVal = preorder[preorderIndex++];
        int inIdx = inIdxMap.get(rootVal);
        TreeNode rootNode = new TreeNode(rootVal);
        rootNode.left = processRoot(preorder, left, inIdx - 1);
        rootNode.right = processRoot(preorder, inIdx + 1, right);
        return rootNode;
    }
}
