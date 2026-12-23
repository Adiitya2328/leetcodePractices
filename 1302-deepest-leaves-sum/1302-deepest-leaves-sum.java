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
    public int deepestLeavesSum(TreeNode root) {
        int depth = maxDepth(root);
        return sum(root,depth);
    }
    private int maxDepth(TreeNode root){
        
        if(root == null) return 0;
        
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        return Math.max(leftDepth,rightDepth)+1;
    }
    private int sum(TreeNode root, int depth){
        if(root==null) return 0;
        if(depth == 1) return root.val;
        int lefSum= sum(root.left,depth-1);
        int rightSum= sum(root.right,depth-1);

        return lefSum+rightSum;
    }
}