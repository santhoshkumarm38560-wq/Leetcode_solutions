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
    // st.pop();
    // int left=mp.getOrDefault(currnode.left,0);
    // if (currnode.left!=null && currnode.val!=currnode.left.val){
    //     left=0;
    // }
    // int right=mp.getOrDefault(currnode.right,0);
    // if (currnode.right!=null && currnode.val!=currnode.right.val){
    //     right=0;
    // }
    // maxuni=Math.max(maxuni, left+right);
    // mp.put(currnode,1+Math.max(left, right));
    public static int get(TreeNode root,int path[]){
        if (root==null){
            return 0;
        }
        int left=get(root.left,path);
        if (root.left!=null && root.val!=root.left.val){
            left=0;
        }
        int right=get(root.right,path);
        if (root.right!=null && root.val!=root.right.val){
            right=0;
        }
        path[0]=Math.max(path[0],left+right);
        return 1+Math.max(left,right);
    }         
    public int longestUnivaluePath(TreeNode root) {
        int path[]=new int[1];
        get(root,path);
        return path[0];
    }
}