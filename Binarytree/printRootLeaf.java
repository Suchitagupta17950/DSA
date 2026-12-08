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
    private void solve(TreeNode node,List<Integer>path,List<List<Integer>>ans){
        if(node==null) return;

        path.add(node.data);
        if(node.left==null && node.right==null){
          ans.add(new ArrayList<>(path));

        }
        solve(node.left,path,ans);
        solve(node.right,path,ans);

        path.remove(path.size()-1);

        

    }
    public List<List<Integer>> allRootToLeaf(TreeNode root) {
        //your code goes here
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>path=new ArrayList<>();
        solve(root,path,ans);
        return ans;

    }
}