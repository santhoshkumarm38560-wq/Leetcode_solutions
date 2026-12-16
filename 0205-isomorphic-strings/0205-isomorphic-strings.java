class Solution {
    public boolean isIsomorphic(String s, String t) {
        if (s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Character> mp=new HashMap<>();
        HashMap<Character,Character> hp=new HashMap<>();
        for (int i=0;i<s.length();i++){
            if (!mp.containsKey(s.charAt(i)) && !hp.containsKey(t.charAt(i))){
                mp.put(s.charAt(i),t.charAt(i));
                hp.put(t.charAt(i),s.charAt(i));
            }
            else{
                if (mp.get(s.charAt(i))==null || hp.get(t.charAt(i))==null || mp.get(s.charAt(i))!=t.charAt(i) || hp.get(t.charAt(i))!=s.charAt(i)){
                    return false;
                }
            }
        }
        return true;
    }
}