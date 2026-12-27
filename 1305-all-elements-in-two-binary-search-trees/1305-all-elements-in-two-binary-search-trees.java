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
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> res1 = new ArrayList<>();
        ArrayList<Integer> res2 = new ArrayList<>();
        ArrayList<Integer> res = new ArrayList<>();
        dfs(root1,res1);
        dfs(root2,res2);
        int i=0,j=0;
        while(res1.size()>i && res2.size()>j){
            if(res1.get(i)<res2.get(j)){
                res.add(res1.get(i));
                i++;
            }
            else{
                res.add(res2.get(j));
                j++;
            }
        }
        while(res1.size()>i) {
            res.add(res1.get(i));
            i++;}

        while(res2.size()>j) {
            res.add(res2.get(j));
            j++;}    
        return res;

    }
    //function for dfs traversal 
    public void dfs(TreeNode root, ArrayList<Integer> arr){
        if(root==null) return;
        dfs(root.left,arr);
        arr.add(root.val);
        dfs(root.right,arr);

    }
}