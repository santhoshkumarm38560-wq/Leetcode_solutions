class Solution {
    public boolean reportSpam(String[] message, String[] bannedWords) {
        HashMap<String,Integer> mp=new HashMap<>();
        int count=0;
        for (int i=0;i<bannedWords.length;i++){
            mp.put(bannedWords[i],1);
        }
        for (int i=0;i<message.length;i++){
            if (mp.containsKey(message[i])){
                count++;
            }
        }
        if (count>=2){
            return true;
        }
        return false;
    }
}