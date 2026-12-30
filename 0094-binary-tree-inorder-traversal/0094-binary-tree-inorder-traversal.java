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
class Solution {//Inorder traversal -> LeftRootRight

public void dfs(TreeNode root,ArrayList<Integer> res){
    if(root==null){
        return ;
    }
    dfs(root.left,res);
    res.add(root.val);
    dfs(root.right,res);
}

    
    public List<Integer> inorderTraversal(TreeNode root) {
        ArrayList<Integer> sol=new ArrayList<>();
        dfs(root,sol);
        return sol;

        
    }
}