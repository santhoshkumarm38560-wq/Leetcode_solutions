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
    public static List<Integer> reverse(List<Integer> arr) {
        int left = 0;
        int right = arr.size() - 1;

        while (left < right) {
            int temp = arr.get(left);
            arr.set(left, arr.get(right));
            arr.set(right, temp);

            left++;
            right--;
        }

        return arr;
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if (root==null){
            return new ArrayList<>();
        }
        List<List<Integer>> list=new ArrayList<>();
        Queue<TreeNode> q=new ArrayDeque<>();
        q.add(root);
        int flag=0;
        while (!q.isEmpty()){
            List<Integer> temp=new ArrayList<>();
            int size=q.size();
            while (size>0){
                TreeNode currnode=q.poll();
                temp.add(currnode.val);
                size--;
                if (currnode.left!=null){
                    q.add(currnode.left);
                }
                if (currnode.right!=null){
                    q.add(currnode.right);
                }
            }
            if (flag==0){
                list.add(temp);
                flag=1;
            }
            else{
                list.add(reverse(temp));
                flag=0;
            }
        }  
        return list;
    
    }
}