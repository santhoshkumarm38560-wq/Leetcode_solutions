class Solution {
    public String removeDuplicateLetters(String s) {
        HashMap<Character,Integer> mp=new HashMap<>();
        Deque<Character> st=new ArrayDeque<>();
        for (int i=0;i<s.length();i++){
            if (!mp.containsKey(s.charAt(i))){
                mp.put(s.charAt(i),i);
            }
            if (mp.containsKey(s.charAt(i))){
                int val=mp.get(s.charAt(i));
                if (val<i){
                    mp.replace(s.charAt(i),i);
                }
            }
        }
        for (int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if (st.contains(ch)){
                continue;
            }
            while (!st.isEmpty() && ch-'a'<=st.peek()-'a' && mp.get(st.peek())>i){
                st.pop();
            }
            st.push(ch);
            
        }
        StringBuilder sb=new StringBuilder();
        for (char ch:st){
            sb.append(ch);
        }
        sb.reverse();
        return sb.toString();
    }
}