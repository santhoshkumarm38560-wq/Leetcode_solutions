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
    int max=Integer.MIN_VALUE;
    public int give(TreeNode root) {
        if (root==null){
            return 0;
        }
        int left=give(root.left);
        if (left<0){
            left=0;
        }
        int right=give(root.right);
        if (right<0){
            right=0;
        }
        max=Math.max(max,root.val+left+right);
        return root.val+Math.max(left,right);
    }
    public int maxPathSum(TreeNode root) {
        // Solution sol=new Solution();
        if (root==null){
            return 0;
        }
        give(root);
        return max;
    }
}