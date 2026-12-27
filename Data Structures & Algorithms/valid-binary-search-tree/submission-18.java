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

        if(root != null){
            q.offer(new Item(root, Long.MIN_VALUE, Long.MAX_VALUE));
        }

        while(!q.isEmpty()){
            Item item = q.poll();
            TreeNode cur = item.node();
            long low = item.low();
            long high = item.high();

            if(cur.val <= low || cur.val >= high){
                return false;
            }
            else{
                if(cur.left != null){
                q.offer(new Item(cur.left, low, cur.val));
            }
            else if(cur.left != null){
                q.offer(new Item(cur.right, cur.val, high));
            }

            }
            

        }
        return q.isEmpty();

        
    }
}
