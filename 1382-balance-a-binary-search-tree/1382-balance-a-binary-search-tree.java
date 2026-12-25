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
    public TreeNode balanceBST(TreeNode root) {
        ArrayList<Integer> res = new ArrayList<>();
        dfsIn(root,res);
        return buildTree(res,0,res.size()-1);

        

    }

    public void dfsIn(TreeNode node , ArrayList<Integer> arr){
        if(node == null) return ;
        dfsIn(node.left,arr);
        arr.add(node.val);
        dfsIn(node.right,arr);
        
    }
    public TreeNode buildTree(ArrayList<Integer> arr, int left,int right){
        if(left>right) return null;
        int mid = (left+right)/2;

        TreeNode root = new TreeNode(arr.get(mid));
        root.left = buildTree(arr , left, mid-1);
        root.right = buildTree(arr, mid+1,right);

        return root;
    }
}