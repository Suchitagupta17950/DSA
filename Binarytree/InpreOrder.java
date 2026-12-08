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
    private TreeNode PreInorder(int[] preorder,int preStart,int preEnd,int[] inorder,int inStart,int inEnd, Map<Integer,Integer>inMap){

        if(preStart>preEnd || inStart>inEnd){
            return null;
        }

        TreeNode root=new TreeNode (preorder[preStart]);

        int inRoot=inMap.get(root.data);
        int numsleft=inRoot-inStart;

        root.left=PreInorder(preorder,preStart+1,preStart+numsleft,inorder,inStart,inRoot-1,inMap);
        root.right=PreInorder(preorder,preStart+numsleft+1,preEnd,inorder,inRoot+1,inEnd,inMap);

        return root;

    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        //your code goes here
        Map<Integer,Integer>inMap=new HashMap<Integer,Integer>();
        for(int i=0;i<inorder.length;i++){
            inMap.put(inorder[i],i);
        }
        TreeNode root=PreInorder(preorder,0,preorder.length-1,inorder,0,inorder.length-1,inMap);

        return root;

    }
}