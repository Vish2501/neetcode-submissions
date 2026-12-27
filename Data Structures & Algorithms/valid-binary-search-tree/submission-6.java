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
    record Item(TreeNode node, long low, long high){}
    public boolean isValidBST(TreeNode root) {
        ArrayDeque<Item> q = new ArrayDeque<>();
        Long low = Long.MIN_VALUE;
        Long high = Long.MAX_VALUE;
        if(root == null){
            return true;
        }
        q.offer(new Item(root, Long.MIN_VALUE,Long.MAX_VALUE));
        while(!q.isEmpty()){
         Item item = q.pop();
         TreeNode cur = item.node();

         if(cur.val <= item.low() || cur.val >= item.high() ){
            return false;
         }
         else{
            if(cur.left != null){
                q.offer(new Item(cur.left, item.low(),cur.val));
                
            }
            if(cur.right != null){
                q.offer(new Item(cur.right, cur.val, item.high()));
                
            }

         }
        }
        return !q.isEmpty();
    }
}
