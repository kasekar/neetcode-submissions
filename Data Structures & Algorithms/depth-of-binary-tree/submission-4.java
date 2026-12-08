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
    public int maxDepth(TreeNode root) {
       Queue <TreeNode> q = new LinkedList<>(); //define Queue

       if(root != null){ //if tree exists, add root to queue
        q.add(root);
       }

        int levels = 0; //define number of levels

        while(!q.isEmpty()){ //if the queue is empty this means no more tree
            int size = q.size(); //define size before the for loop as it changes once the queue is polled and added to
            for(int i = 0; i < size; i++){ //loop through the queue
                TreeNode node = q.poll(); //pop the TreeNode into a value "node" (removing it from the queue)

                if(node.left != null){ //if the node to its left is not null we add it to the queue
                    q.add(node.left);
                }
                if(node.right != null){//if the node to its left is not null we add it to the queue
                    q.add(node.right);
                }
            }
            //after every "size" amount of polls we are on a new level, therefore we increment levels after the while loop is finished
            levels++;
        }

        //return bb
        return levels;
    }
}
