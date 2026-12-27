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
    int sum=0;
    public int sumEvenGrandparent(TreeNode root) {
        dfs(root,null,null);
        return sum;
    }
    //created a dfs function to traverse with parent and grandparent 
    public void dfs(TreeNode curr,TreeNode parent, TreeNode grandparent){
        if(curr == null ) return ;
        if(grandparent!=null && grandparent.val%2==0){
            sum+=curr.val;//checked the condition to add the val's
        }
        dfs(curr.left,curr,parent);
        dfs(curr.right,curr,parent);
    }
}