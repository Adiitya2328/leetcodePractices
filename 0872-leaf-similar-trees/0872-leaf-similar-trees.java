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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> res1 = new ArrayList<Integer>();
        ArrayList<Integer> res2 = new ArrayList<Integer>();
//created two different arraylist to dynamically store the leaf Nodes 
        leafStore(root1,res1);
        leafStore(root2,res2);

        return res1.equals(res2);//just compare the two arraylist for equality
    }
//created a function to directly add the leaf nodes in list 
    public void leafStore(TreeNode node, List<Integer> res){
        if(node ==null)return ;

        if(node.left== null && node.right==null){
            res.add(node.val);
        }

        leafStore(node.left,res);
        leafStore(node.right,res);
    }
}