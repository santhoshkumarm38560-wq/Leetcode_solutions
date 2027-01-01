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
    public int longestUnivaluePath(TreeNode root) {
         if (root==null){
            return 0;
        }
        int maxuni=0;
        Stack<TreeNode> st=new Stack<>();
        HashMap<TreeNode,Integer> mp=new HashMap<>();
        st.push(root);
        while (!st.isEmpty()){
            TreeNode currnode=st.peek();
            if (currnode.left!=null && !mp.containsKey(currnode.left)){
                st.push(currnode.left);
            }
            else if (currnode.right!=null && !mp.containsKey(currnode.right)){
                st.push(currnode.right);
            }
            else{
                st.pop();
                int left=mp.getOrDefault(currnode.left,0);
                if (currnode.left!=null && currnode.val!=currnode.left.val){
                    left=0;
                }
                int right=mp.getOrDefault(currnode.right,0);
                if (currnode.right!=null && currnode.val!=currnode.right.val){
                    right=0;
                }
                maxuni=Math.max(maxuni, left+right);
                mp.put(currnode,1+Math.max(left, right));
            }
        }
        return maxuni; 
    }
}