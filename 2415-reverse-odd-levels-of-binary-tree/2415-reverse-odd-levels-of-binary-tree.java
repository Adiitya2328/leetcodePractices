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
    public TreeNode reverseOddLevels(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        if(root==null ) return null;
        q.offer(root);
        int level=0;
        while(!q.isEmpty()){
            int n  = q.size();
            ArrayList<TreeNode> list = new ArrayList<>();

            for(int i=0;i<n;i++){
                TreeNode curr = q.poll();
                list.add(curr);
                
                if(curr.left!=null) q.offer(curr.left);
            if(curr.right!=null) q.offer(curr.right);
            }
            if(level%2 != 0){
                int low=0;
                int high = list.size()-1;
                while(low<high){
                    int temp = list.get(low).val;
                    list.get(low).val =list.get(high).val;
                    list.get(high).val = temp;

                    low++;
                    high--;
                }
                    
                }
            level++;
            
        }
        return root;
    }
}