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
        Stack<TreeNode> s = new Stack<>();

        if(root != null){
            s.push(root);
        }
        while(!s.isEmpty()){
            TreeNode current = s.pop();
            TreeNode temp = current.left;
            current.left = current.right;
            current.right = temp;

            if(current.left != null){
                s.push(current.left);
            }
            if(current.right != null){
                s.push(current.right);
            }
        }
        return root;
        
        
    }
}
