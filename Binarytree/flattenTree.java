//Iterative approach

/* class TreeNode {
       int val;
       TreeNode left, right;
       TreeNode(int x) { val = x; }
   }
*/

class Solution {
    public void flatten(TreeNode root) {
        // Your code goes here
        if(root==null){
            return;
        }
        Stack<TreeNode>st=new Stack<>();
        st.push(root);
        

        while(!st.isEmpty()){
            TreeNode curr=st.pop();

            if(curr.right!=null){
                st.push(curr.right);
            }
            if(curr.left!=null){
                st.push(curr.left);
            }
            if(!st.isEmpty()){
                curr.right=st.peek();
            }
            curr.left=null;


        }
    }
}

//Recursive approach
/* class TreeNode {
       int val;
       TreeNode left, right;
       TreeNode(int x) { val = x; }
   }
*/

class Solution {
    TreeNode prev=null;
    public void flatten(TreeNode root) {
        // Your code goes here

        if(root==null){
            return ;
        }
        flatten(root.right);
        flatten(root.left);

        root.right=prev;
        root.left=null;

        prev=root;

        
    }
}