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
    public int findTilt(TreeNode root) {
        if (root==null){
            return 0;
        }
        int sum=0;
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
                int right=mp.getOrDefault(currnode.right,0);
                sum=sum+Math.abs(left-right);
                mp.put(currnode,currnode.val+left+right);
            }
        }
        return sum;
    }
}