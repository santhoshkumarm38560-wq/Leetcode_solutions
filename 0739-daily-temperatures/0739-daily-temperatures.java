class Solution {
    public int[] dailyTemperatures(int[] arr) {
        Deque<Integer> st=new ArrayDeque<>();
        int ans[]=new int[arr.length];
        for (int i=0;i<arr.length;i++){
            while (!st.isEmpty() && arr[i]>arr[st.peek()]){
                int idx=st.pop();
                int cal=i-idx;
                ans[idx]=cal;
            }
            st.push(i);
        }
        return ans;
    }
}