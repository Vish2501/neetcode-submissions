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
    public TreeNode invertTree(TreeNode root) {
        ArrayDeque<TreeNode> st = new ArrayDeque<>();

        if(root == null){
            return null;
        }
        st.push(root);
        while(!st.isEmpty()){
            TreeNode cur = st.pop();
            TreeNode temp = cur.left;
            cur.left = cur.right;
            cur.right = temp;
            if(cur.left != null){
                   st.push(cur.left);
            }
           if(cur.right != null){
                   st.push(cur.right);
            }


        }

        return root;
        
    }
}
