class Solution {
    public static int largestRectangleArea(int[] arr) {
        int largest=0;
        for (int i=0;i<arr.length;i++){
            int j=i-1;
            int k=i+1;
            while (j>=0 && arr[i]<=arr[j]){
                j--;
            }
            while (k<arr.length && arr[i]<=arr[k]){
                k++;
            }
            int width=k-j-1;
            int max=arr[i]*width;
            largest=Math.max(largest, max);
        }
        return largest;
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