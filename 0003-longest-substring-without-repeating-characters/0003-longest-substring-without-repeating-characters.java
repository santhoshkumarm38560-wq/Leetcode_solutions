class Solution {
    public static boolean check(StringBuilder sb){
        HashSet<Character> set=new HashSet<>();
        for (int i=0;i<sb.length();i++){
            set.add(sb.charAt(i));
        }
        if (set.size()!=sb.length()){
            return false;
        }
        return true;
    }
    public int lengthOfLongestSubstring(String s) {
        int max=0;
        int left=0;
        StringBuilder sb=new StringBuilder();
        for (int right=0;right<s.length();right++){
            sb.append(s.charAt(right));
            while (left<=right && !check(sb)){
                sb.deleteCharAt(0);
                left++;
            }
            max=Math.max(max,right-left+1);
        }
        return max;
    }
}