class Solution {
    public static int getMin(TreeMap<Integer,Integer> mp,int x){
        int count=0;
        for (int val:mp.keySet()){
            if (val<0){
                count+=mp.get(val);
            }
            if (count>=x){
                return val;
            }
        }
        return 0;
    }
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        TreeMap<Integer,Integer> mp=new TreeMap<>();
        int ans[]=new int[nums.length-k+1];
        for (int i=0;i<k;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }
        ans[0]=getMin(mp,x);
        for (int i=k;i<nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
            mp.put(nums[i-k],mp.getOrDefault(nums[i-k],0)-1);
            if (mp.get(nums[i-k])==0){
                mp.remove(nums[i-k]);
            }
            ans[i-k+1]=getMin(mp,x);
        }
        return ans;
    }
}