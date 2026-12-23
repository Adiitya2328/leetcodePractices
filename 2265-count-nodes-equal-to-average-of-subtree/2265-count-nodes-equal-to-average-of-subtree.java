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
    public int averageOfSubtree(TreeNode root) {
        if(root == null) return 0;
        int avg = sum(root)/size(root);//calculating the avg using recursive function 
        int count =0;
        if(avg == root.val)count++;
        int left= averageOfSubtree(root.left);
        int right = averageOfSubtree(root.right);
        return left+right+ count;
        
    }
    public int size(TreeNode  root){//calculate the size of any subtree 
        if(root==null)return 0;     //just add the count in left , right,and itself
        int leftSize = size(root.left);
        int rightSize = size(root.right);
        return leftSize+rightSize +1;
    }
    public int sum(TreeNode root){//calculate the sum of nodes in a subtree
        if(root==null)return 0;
        int val = root.val;
        int leftSum = sum(root.left);
        int rightSum = sum(root.right);
        return leftSum+rightSum+val;
    }
}