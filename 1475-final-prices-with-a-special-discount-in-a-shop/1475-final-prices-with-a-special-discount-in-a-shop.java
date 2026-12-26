class Solution {
    public int[] finalPrices(int[] arr) {
        Deque<Integer> st=new ArrayDeque<>();
        int ans[]=new int[arr.length];
        for (int i=0;i<arr.length;i++){
            while (!st.isEmpty() && arr[i]<=arr[st.peek()]){
                int idx=st.pop();
                int discount=arr[idx]-arr[i];
                ans[idx]=discount;
            }
            st.push(i);
        }
        while (!st.isEmpty()){
            int idx=st.pop();
            ans[idx]=arr[idx];
        }
        return ans;
    }
}