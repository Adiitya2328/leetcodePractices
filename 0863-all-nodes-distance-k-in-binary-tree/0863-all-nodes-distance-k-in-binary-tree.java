/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    //do a bfs traversal to mark each nodes parent Node
    public void markParents(TreeNode root, Map<TreeNode, TreeNode> parent_track , TreeNode target){
        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode current = queue.poll();
            if(current.left!=null){
                parent_track.put(current.left,current);
                queue.offer(current.left);
            }
            if(current.right!=null){
                parent_track.put(current.right,current);
                queue.offer(current.right);
            }
        }
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode,TreeNode> parent_track = new HashMap<>();
        markParents(root,parent_track,target);//mark parent node for each 
        Map<TreeNode ,Boolean> visited = new HashMap<>();//created a map to set them as true if visited to not again visit
        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        queue.offer(target);//start with the target node
        visited.put(target,true);
        int curr_level =0;//distance counter
        while(!queue.isEmpty()){
            int size = queue.size();
            if(curr_level == k)break;
            curr_level+=1;

            for(int i=0;i<size;i++){
                TreeNode current = queue.poll();//check if the left is not null and not visited then add it to the queue
                if(current.left!=null && visited.get(current.left)==null){
                    queue.offer(current.left);
                    visited.put(current.left,true);
                }//check if the right is not null and not visited then add it to the queue
                if(current.right!=null && visited.get(current.right)==null){
                    queue.offer(current.right);
                    visited.put(current.right,true);
                }//check if the parent node is not null and not visited then add it to the queue
                if(parent_track.get(current)!=null && visited.get(parent_track.get(current) )==null){
                    queue.offer(parent_track.get(current));
                    visited.put(parent_track.get(current), true);
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        while(!queue.isEmpty()){
            TreeNode curr = queue.poll();
            result.add(curr.val);
        }
        return result;
    }
}