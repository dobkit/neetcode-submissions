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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null) return "[]";
        StringBuilder enStr = new StringBuilder("[");
        Queue<TreeNode> preQ = new LinkedList<>();
        preQ.offer(root);
        int counter = 1;
        while(preQ.size() != 0 && counter > 0) {
            TreeNode node = preQ.poll();
            if (node != null) {
                counter--;
                enStr.append(Integer.toString(node.val) + ",");
                preQ.offer(node.left);
                preQ.offer(node.right);
                counter += (node.left != null ? 1 : 0);
                counter += (node.right != null ? 1 : 0);
            }
            else {
                enStr.append("null,");
            }
        }
        enStr.deleteCharAt(enStr.length() - 1);
        enStr.append("]");
        return enStr.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data.equals("[]")) return null;
        int startIdx = 1;
        int nextIdx = data.indexOf(",", startIdx);
        nextIdx = nextIdx == -1 ? data.length() - 1 : nextIdx;
        int val = Integer.parseInt(data.substring(startIdx, nextIdx));
        TreeNode root = new TreeNode(val);
        startIdx = nextIdx + 1;
        Queue<TreeNode> preQ = new ArrayDeque<TreeNode>();
        preQ.offer(root);
        while (preQ.size() != 0) {
            TreeNode node = preQ.poll();

            if (startIdx > data.length() - 1) break;
            nextIdx = data.indexOf(",", startIdx);
            nextIdx = nextIdx == -1 ? data.length() - 1 : nextIdx;
            String strV1 = data.substring(startIdx, nextIdx);
            if (!strV1.equals("null")) {
                int val1 = Integer.parseInt(strV1);
                TreeNode rootL = new TreeNode(val1);
                node.left = rootL;
                preQ.offer(rootL);
            }
            startIdx = nextIdx + 1;

            if (startIdx > data.length() - 1) break;
            nextIdx = data.indexOf(",", startIdx);
            nextIdx = nextIdx == -1 ? data.length() - 1 : nextIdx;
            String strV2 = data.substring(startIdx, nextIdx);
            if (!strV2.equals("null")) {
                int val2 = Integer.parseInt(strV2);
                TreeNode rootR = new TreeNode(val2);
                node.right = rootR;
                preQ.offer(rootR);
            }
            startIdx = nextIdx + 1;
        }
        return root;
    }
}
