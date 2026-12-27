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
        List<List<Integer>> res = new ArrayList<>();
        ArrayDeque<Pair<TreeNode, Integer>> st = new ArrayDeque<>();

        if (root != null) {
            st.push(new Pair<>(root, 0));
        }

        while (!st.isEmpty()) {
            Pair<TreeNode, Integer> pair = st.pop();
            TreeNode curr = pair.getKey();
            int depth = pair.getValue();

            if (res.size() == depth) {
                res.add(new ArrayList<>());
            }
            if (curr != null) {
                res.get(depth).add(curr.val);
            }
             if (curr.right != null) {
                st.push(new Pair<>(curr.right, depth+1));
            }
            if (curr.left != null) {
                st.push(new Pair<>(curr.left, depth+1));
            }
           

          
        }
        return res;
    }
}
