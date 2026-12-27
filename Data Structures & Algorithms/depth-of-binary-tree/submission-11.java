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
    public int maxDepth(TreeNode root) {
        ArrayDeque<TreeNode> q = new ArrayDeque<>();
        if(root== null){
            return 0;
        }
        q.offer(root);
        int leftM = 1;
        int rightM = 1;
        int maxd =0;
        while(!q.isEmpty()){
            TreeNode cur = q.poll();
            if(cur.right != null){
                q.offer(cur.right);
                leftM ++;
            }
             if(cur.left != null){
                q.offer(cur.left);
                rightM++;
            }
            maxd= Math.max(rightM, leftM);

        }
        return maxd;

    }
}
