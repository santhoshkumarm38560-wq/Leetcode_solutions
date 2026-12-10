class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>mp=new HashMap<>();
        for (int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }
        for (int i=0;i<operations.length;i++){
            int arr[]=operations[i];
            int val=mp.get(arr[0]);
            nums[val]=arr[1];
            mp.remove(arr[0]);
            mp.put(arr[1],val);
        }
        return nums;
    }
}