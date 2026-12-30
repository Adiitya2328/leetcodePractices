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
class Solution {//Preorder Traversal -> rootLeftRight
public void dfs(TreeNode root,ArrayList<Integer> res){
    if(root==null){
        return ;
    }
    res.add(root.val);
    dfs(root.left,res);
    dfs(root.right,res);

}

    public List<Integer> preorderTraversal(TreeNode root) {
        ArrayList<Integer> sol = new ArrayList<>();
        dfs(root,sol);
        return sol;
        
    }
}