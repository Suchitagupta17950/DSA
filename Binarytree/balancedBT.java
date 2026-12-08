/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int data;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int val) { data = val; left = null, right = null }
 * }
 **/

class Solution {
    public boolean isBalanced(TreeNode root) {
        //your code goes here
        return isBalancedHeight(root) !=-1;

	}
    private int isBalancedHeight(TreeNode root){
        if(root==null)  return 0;

        int leftHeight=isBalancedHeight(root.left);
        if(leftHeight==-1) return -1;
        int rightHeight=isBalancedHeight(root.right);
        if(rightHeight==-1) return -1;

        if(Math.abs(leftHeight-rightHeight)>1) return -1;
        return Math.max(leftHeight,rightHeight) +1;
    }
}