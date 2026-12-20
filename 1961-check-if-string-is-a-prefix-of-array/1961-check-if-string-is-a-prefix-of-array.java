class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int pointer=0;
        StringBuilder sb=new StringBuilder();
        for (int i=0;i<words.length;i++){
            String temp=words[i];
            if (pointer+temp.length()>s.length()){
                return false;
            }
            int len=temp.length();
            String sub=s.substring(pointer,pointer+temp.length());
            if (!temp.equals(sub)){
                break;
            }
            sb.append(sub);
            if (sb.toString().equals(s)){
                return true;
            }
            pointer=pointer+temp.length();
        }
        return false;
    }
}