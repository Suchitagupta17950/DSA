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
    public List<Integer> inorder(TreeNode root) {
        //your code goes here
        List<Integer> inord=new ArrayList<>();

        helper(root,inord);

        return inord;

    }
    private void helper(TreeNode root,List<Integer>inord){
        if(root==null) return;

        helper(root.left,inord);
        inord.add(root.data);
        helper(root.right,inord);
    }
}

//Iterative Inorder Traversal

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
    public List<Integer> inorder(TreeNode root) {
        //your code goes here
        List<Integer>in=new ArrayList<Integer>();
        Stack<TreeNode>st=new Stack<TreeNode>();
        TreeNode node=root;

        while(true){
            if(node!=null){
                st.push(node);
                node=node.left;
            }
            else{
                if(st.isEmpty()){
                    break;
                }
                node=st.pop();
                in.add(node.data);
                node=node.right;
            }
        }
        return in;
    }
}