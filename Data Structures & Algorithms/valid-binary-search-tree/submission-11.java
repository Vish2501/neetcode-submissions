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
        if(root == null){
            return true;
        }
        int min = Long.MIN_VALUE;
        int max = Long.MAX_VALUE;
        return dfs(root, min,max);

        
    }

    public boolean dfs(TreeNode node, int min, int max){
        if(node == null){
            return true;
        }

        if((min != null && node.val <= min) || (max != null && node.val >= max)){
            return false;
        }
        return dfs(node.left, min, node.val) && dfs(node.right, node.val, max);
    }

}
