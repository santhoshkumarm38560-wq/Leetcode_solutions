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
class trio{
    TreeNode root;
    int vertical;
    int level;
    trio(TreeNode root,int vertical,int level){
        this.root=root;
        this.vertical=vertical;
        this.level=level;
    }
}
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        if (root==null){
            return new ArrayList<>();
        }
        List<List<Integer>> ans=new ArrayList<>();
        TreeMap<Integer,TreeMap<Integer,List<Integer>>> mp=new TreeMap<>();
        Queue<trio> q=new ArrayDeque<>();
        q.add(new trio(root,0, 0));
        while (!q.isEmpty()){
            int size=q.size();
            while (size>0){
                trio t=q.poll();
                if (!mp.containsKey(t.vertical)){
                    List<Integer> list=new ArrayList<>();
                    list.add(t.root.val);
                    TreeMap<Integer,List<Integer>> np=new TreeMap<>();
                    np.put(t.level,list);
                    mp.put(t.vertical,np);
                }
                else{
                    if (!mp.get(t.vertical).containsKey(t.level)){
                        List<Integer> list=new ArrayList<>();
                        list.add(t.root.val);
                        mp.get(t.vertical).put(t.level, list);
                    }
                    else{
                        List<Integer> list=mp.get(t.vertical).get(t.level);
                        list.add(t.root.val);
                        list.sort(null);
                    }
                }
                size--;
                if (t.root.left!=null){
                    q.add(new trio(t.root.left,t.vertical-1,t.level+1));
                }
                if (t.root.right!=null){
                    q.add(new trio(t.root.right,t.vertical+1,t.level+1));
                }
            }
        }
        for (Map.Entry<Integer, TreeMap<Integer, List<Integer>>> entry : mp.entrySet()) {
            List<Integer> list=new ArrayList<>();
            TreeMap<Integer, List<Integer>> inner=entry.getValue();

            for (Map.Entry<Integer, List<Integer>> e : inner.entrySet()) {
                list.addAll(e.getValue());
            }

            ans.add(list);
        }
        return ans;
    }
}