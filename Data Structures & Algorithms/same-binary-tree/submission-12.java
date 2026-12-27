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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode> b1 = new LinkedList<>();
    Queue<TreeNode> b2 = new LinkedList<>();
        b1.offer(p);
        b2.offer(q);
        while(!b1.isEmpty() && !b2.isEmpty()){
            for(int i=0; i<b1.size();i++){
                TreeNode nodeP = b1.poll();
                TreeNode nodeQ = b2.poll();
                if(nodeP == null && nodeQ == null){
                    continue;
                }
                if(nodeP == null || nodeQ == null || nodeP.val != nodeQ.val){
                    return false;
                }
                b1.offer(nodeP.left);
                b1.offer(nodeP.right);
                b2.offer(nodeQ.left);
                b2.offer(nodeQ.right);
                
            }
        }
        return true;

    }
}
