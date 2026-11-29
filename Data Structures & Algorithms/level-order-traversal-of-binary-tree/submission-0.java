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
    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) return new ArrayList<List<Integer>>();
        List<List<Integer>> result = new ArrayList<List<Integer>>();
        Queue<TreeNode> levelQ = new ArrayDeque<TreeNode>();
        levelQ.offer(root);
        while(!levelQ.isEmpty()){
            List<Integer> curLevel = new ArrayList<Integer>();
            int qSize = levelQ.size();
            for(int i = 0; i < qSize; i++) {
                curLevel.add(levelQ.peek().val);
                TreeNode curNode = levelQ.poll();
                if (curNode.left != null) levelQ.offer(curNode.left);
                if (curNode.right != null) levelQ.offer(curNode.right);
            }
            result.add(curLevel);
        }
        return result;
    }
}
