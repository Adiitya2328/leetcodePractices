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
// class Solution {
//     public TreeNode insertIntoBST(TreeNode root, int val) {
//         if(root == null) return new TreeNode(val);

//         TreeNode cur = root;
//         while(true){
//             if(cur.val<= val){
//                 if(cur.right!=null)cur=cur.right;
//                 else{
//                     cur.right = new TreeNode(val);
//                     break;
//                 }
//             }
//             else{
//                 if(cur.left!=null)cur = cur.left;
//                 else{
//                     cur.left = new TreeNode(val);
//                 break;
//                 }
//             }
//         }
//         return root;
//     }
// }

class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
            if(root==null){//Recursive Approach to insert the node 
                return new TreeNode(val);
            }
            if(val>root.val){//if greater then move to right 
                root.right=insertIntoBST(root.right,val);
            }else{//if smaller then move to left
               root.left=insertIntoBST(root.left,val);
            }

            return root;
    }
}