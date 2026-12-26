class Solution {
    public static int largestRectangleArea(int[] arr) {
        Deque<Integer> st=new ArrayDeque<>();
        int nse=arr.length;
        int pse=-1;
        int max=0;
        for (int i=0;i<arr.length;i++){
            while (!st.isEmpty() && arr[i]<arr[st.peek()]){
                int element=st.pop();
                nse=i;
                pse=st.isEmpty() ? -1 :st.peek();
                int area=arr[element]*(nse-pse-1);
                max=Math.max(max,area);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int element=st.pop();
            nse=arr.length;
            pse=st.isEmpty() ? -1 :st.peek();
            int area=arr[element]*(nse-pse-1);
            max=Math.max(max,area);
        }
        return max;
    }
    public static int maximal_rectangle(char arr[][]){
        int ans[][]=new int[arr.length][arr[0].length];
        for (int j=0;j<arr[0].length;j++){
            int sum=0;
            for (int i=0;i<arr.length;i++){
                sum+=Character.getNumericValue(arr[i][j]);
                if (arr[i][j]=='0'){
                    sum=0;
                }
                ans[i][j]=sum;
            }
        }
        int max=Integer.MIN_VALUE;
        for (int i=0;i<arr.length;i++){
            int area=largestRectangleArea(ans[i]);
            max=Math.max(max,area);
        }
        return max;
    }
    public int maximalRectangle(char[][] matrix) {
        return maximal_rectangle(matrix);
    }
}