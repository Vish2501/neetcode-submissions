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
       
        ArrayDeque<TreeNode> q = new ArrayDeque<>();
        List<List<Integer>> res = new ArrayList<>();
        
        q.offer(root);
        while(!q.isEmpty()){
            int size = q.size();
            TreeNode curr = q.poll();
            for(int i=0; i<size; i++){
                
                res.add(new ArrayList<>());
                res.get(i).add(curr.val);

            }
            if(curr.left != null){
                q.offer(curr.left);
            }
             if(curr.right != null){
                q.offer(curr.right);
            }


        }

        return res;
    }
}
