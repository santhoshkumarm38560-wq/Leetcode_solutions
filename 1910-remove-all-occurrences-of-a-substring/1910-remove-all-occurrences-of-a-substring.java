class Solution {
    public static String extract(Stack<Character> st, String part) {
        StringBuilder sb = new StringBuilder();

        if (st.size() < part.length()) {
            return "";
        }

        for (int i = 0; i < part.length(); i++) {
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }

  public static void put(Stack<Character> st, String in) {
    for (int i = 0; i < in.length(); i++) {
        st.push(in.charAt(i));
    }
}
    public String removeOccurrences(String s, String part) {
        StringBuilder sb=new StringBuilder();
        Stack<Character> st=new Stack<>();
        for (int i=0;i<s.length();i++){
            st.add(s.charAt(i));
            String comp=extract(st,part);
            if (!comp.equals(part)){
                put(st,comp);
            }
        }
        while (!st.isEmpty()){
            sb.append(st.pop());
        }
        sb.reverse();
        return sb.toString();
    }
}