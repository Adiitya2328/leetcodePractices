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
    public void dfs(TreeNode root,ArrayList<Integer>res){
        if(root==null){
            return ;
        }
        dfs(root.left,res);
        dfs(root.right,res);
        res.add(root.val);

    }
    
    public List<Integer> postorderTraversal(TreeNode root) {
        ArrayList<Integer> sol = new ArrayList<>();
        dfs(root,sol);
        return sol;
        
    }
}