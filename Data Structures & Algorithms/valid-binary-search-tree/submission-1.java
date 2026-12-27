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
    public boolean isValidBST(TreeNode root) {
        ArrayDeque<TreeNode> q = new ArrayDeque<>();
        Long low = Long.MIN_VALUE;
        Long high = Long.MAX_VALUE;
        if(root == null){
            return true;
        }
        q.offer(root);
        while(!q.isEmpty()){
         TreeNode cur = q.pop();
         if(cur <= low || cur >= high ){
            return false;
         }
         else{
            if(cur.left != null){
                q.offer(cur.left);
                high = cur.val;
            }
            if(cur.right != null){
                q.offer(cur.right);
                low = cur.val;
            }

         }
        }
    }
}
