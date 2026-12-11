class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i=0;
        int j=0;
        while (i<s.length() && j<t.length()){
            char ch=s.charAt(i);
            char next=(char)((ch-'a'+1)%26 +'a');
            if (ch==t.charAt(j) || next==t.charAt(j)){
                j++;
            }
            i++;
        }
        return j==t.length();
    }
}