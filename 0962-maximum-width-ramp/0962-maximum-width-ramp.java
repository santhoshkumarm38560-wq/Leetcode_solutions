class Solution {
    public int maxWidthRamp(int[] arr) {
        Deque<Integer> st=new ArrayDeque<>();
        for (int i=0;i<arr.length;i++){
            if (st.isEmpty()){
                st.push(i);
            }
            else if(!st.isEmpty() && arr[i]<arr[st.peek()]){
                st.push(i);
            }
        }
        int maxi=0;
        for (int i=arr.length-1;i>=0;i--){
            while (!st.isEmpty()){
                if (arr[i]>=arr[st.peek()]){
                    int idx=st.pop();
                    maxi=Math.max(maxi,i-idx);
                }
                else{
                    break;
                }
            }
        }
        return maxi;
    }
}