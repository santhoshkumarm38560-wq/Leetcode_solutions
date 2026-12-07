class Solution {
    public int minSwaps(String s) {
        int depth=0;
        int curr=0;
        int ans=0;
        for (int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if (ch=='['){
                depth+=1;
            }
            else{
                if (depth>0){
                    depth-=1;
                }
                else{
                    depth+=1;
                    ans+=1;
                }
            }
        }
        return ans;
    }
}