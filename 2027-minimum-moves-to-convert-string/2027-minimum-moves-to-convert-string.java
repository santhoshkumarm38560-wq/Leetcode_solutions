class Solution {
    // public static int check(String s){
    //     if (s.indexOf('X')==-1){
    //         return 0;
    //     }
    //     else{
    //         return 1;
    //     }
    // }
    public int minimumMoves(String s) {
        int count=0;
        for (int i=0;i<s.length();i++){
            if (s.charAt(i)=='X'){
                count++;
                i=Math.min(i+2,s.length());
            }
        }
        return count;
    }
}