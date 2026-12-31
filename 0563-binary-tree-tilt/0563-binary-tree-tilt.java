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
    public static int tilt(TreeNode root,int tilt[]){
        if (root==null){
            return 0;
        }
        int left=tilt(root.left,tilt);
        int right=tilt(root.right,tilt);
        tilt[0]=tilt[0]+Math.abs(left-right);
        return root.val+right+left;
    }
    public int findTilt(TreeNode root) {
        int tilt[]=new int[1];
        tilt(root,tilt);
        return tilt[0];
    }
}