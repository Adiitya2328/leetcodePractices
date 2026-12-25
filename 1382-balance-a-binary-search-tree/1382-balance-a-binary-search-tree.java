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
    ArrayList<TreeNode> res = new ArrayList<>();
    public TreeNode balanceBST(TreeNode root) {
        dfsIn(root);
        return buildTree(0,res.size()-1);

        
    }
//as per hint create a sorted inorder array using the tree and then create a Bst from it 
    public void dfsIn(TreeNode node ){
        if(node == null) return ;
        dfsIn(node.left);
        res.add(node);
        dfsIn(node.right);
        
    }
    public TreeNode buildTree( int left,int right){
        if(left>right) return null;
        int mid = (left+right)/2;

        TreeNode root = res.get(mid);
        root.left = buildTree( left, mid-1);
        root.right = buildTree( mid+1,right);

        return root;
    }
}