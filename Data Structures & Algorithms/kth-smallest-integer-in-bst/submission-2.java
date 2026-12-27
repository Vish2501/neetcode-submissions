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
        ArrayDeque<TreeNode> st = new ArrayDeque<>();
        int visited = 0;
        TreeNode cur = root;
        
        st.push(cur);
        while(cur != null && !st.isEmpty()){
            while(cur != null){
                st.push(cur);
                cur = cur.left;
            }
            cur = st.pop();
            visited +=1;
            if(visited == k){
                return cur.val;
            }
            cur = cur.right;

        }

        return -1;
    }
}
