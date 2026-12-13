class Solution {
    public String decodeMessage(String key, String message) {
        HashMap<Character,Character> map=new HashMap<>();
        int cnt=0;
        for(int i=0;i<key.length();i++){
            if(Character.isLetter(key.charAt(i)) && !map.containsKey(key.charAt(i)) && key.charAt(i)!=' '){
                map.put(key.charAt(i),(char)(cnt+97));
                cnt++;
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<message.length();i++){
            char ch;
            if(Character.isLetter(message.charAt(i))){
                ch=map.get(message.charAt(i));
            }
            else{
                ch=' ';
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}