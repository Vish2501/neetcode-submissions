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
        Deque<TreeNode> q = new ArrayDeque<>();

        if(root != null){
            q.offer(root);

        }
        while(!q.isEmpty()){
            TreeNode cur = q.pop();
            if(cur.left != null && cur.right != null){
                TreeNode temp = cur.left;
                cur.left = cur.right;
                cur.right = temp;
                  q.offer(cur.left);
            q.offer(cur.right);
            }
            System.out.println(cur.val);

          


        }

        return root;

    }
}
