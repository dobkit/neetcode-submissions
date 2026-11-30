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
    public List<Integer> rightSideView(TreeNode root) {
        if (root == null) return new ArrayList<Integer>();
        List<Integer> result = new ArrayList<Integer>();
        Queue<TreeNode> levelQ = new ArrayDeque<TreeNode>();
        levelQ.offer(root);
        while (!levelQ.isEmpty()) {
            List<Integer> levelElement = new ArrayList<Integer>();
            int qSize = levelQ.size();
            for (int i = 0; i < qSize; i++) {
                TreeNode currNode = levelQ.poll();
                levelElement.add(currNode.val);
                if (currNode.left != null) levelQ.offer(currNode.left);
                if (currNode.right != null) levelQ.offer(currNode.right);
            }
            result.add(levelElement.get(levelElement.size() - 1));
        }
        return result;
    }
}
