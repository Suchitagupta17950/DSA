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
    public TreeNode bstFromPreorder(int[] preorder) {
        //your code goes here
        return BST(preorder,Integer.MAX_VALUE,new int[]{0});
    }
    private TreeNode BST(int[] preorder,int bound,int[] i){
        if(i[0]==preorder.length || preorder[i[0]]>bound){
            return null;
        }

        TreeNode root=new TreeNode(preorder[i[0]++]);
        root.left=BST(preorder,root.data,i);
        root.right=BST(preorder,bound,i);

        return root;
    }
}
