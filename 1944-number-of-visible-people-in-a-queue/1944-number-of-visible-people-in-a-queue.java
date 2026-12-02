class Solution {
    public int[] canSeePersonsCount(int[] arr) {
        Deque<Integer> st = new ArrayDeque<>();
        int ans[]=new int[arr.length];
        for (int i=arr.length-1;i>=0;i--){
            int count=0;
                while (!st.isEmpty() && arr[i]>arr[st.peek()]){
                    count++;
                    st.pop();
                }
                if (!st.isEmpty()){
                    count++;
                }
                ans[i]=count;
                st.push(i);
        }
        return ans;
    }

}