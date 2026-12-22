class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> list=new ArrayList<>();
        Deque<Integer> q=new ArrayDeque<>();
        for (int i=0;i<nums.length;i++){
            if (!q.isEmpty() && q.peekFirst()<=i-k){
                q.pollFirst();
            }
            while (!q.isEmpty() && nums[q.peekLast()]<=nums[i]){
                q.pollLast();
            }
            q.addLast(i);
            if (i>=k-1){
                list.add(nums[q.peekFirst()]);
            }
        }
        int ans[]=new int[list.size()];
        int j=0;
        for (int i:list){
            ans[j]=i;
            j++;
        }
        return ans;
    }
}