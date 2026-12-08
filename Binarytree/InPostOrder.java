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
    private TreeNode PostIn(int[] postorder,int postStart,int postEnd,int[] inorder,int instart,int inEnd, HashMap<Integer,Integer>hm){
        if(postStart>postEnd || instart>inEnd){
            return null;
        }
        TreeNode root=new TreeNode(postorder[postEnd]);
        int inRoot=hm.get(root.data);
        int numsleft=inRoot-instart;

        root.left=PostIn(postorder,postStart,postStart+numsleft-1,inorder,instart,inRoot-1,hm);
        root.right=PostIn(postorder,postStart+numsleft,postEnd-1,inorder,inRoot+1,inEnd,hm);

        return root;
    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        //your code goes here

        if(inorder.length!=postorder.length){
            return null;
        }
        HashMap<Integer,Integer>hm=new HashMap<Integer,Integer>();

        for(int i=0;i<inorder.length;i++){
            hm.put(inorder[i],i);
        }
        TreeNode root=PostIn(postorder,0,postorder.length-1,inorder,0,inorder.length-1,hm);
        return root;
    }
}