class Solution {
    public int minSteps(String s, String t) {
        /*HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<t.length();i++){
            if(map.containsKey(t.charAt(i))){
                if(map.get(t.charAt(i))==1){
                    map.remove(t.charAt(i));
                }
                else{
                    map.put(t.charAt(i),map.get(t.charAt(i))-1);
                }
            }
        }
        int ans=0;
        for(char ch:map.keySet()){
            ans+=map.get(ch);
        }
        return ans;*/
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
            freq[t.charAt(i)-'a']--;
        }
        int ans=0;
        for(int i:freq){
            if(i>0){
                ans+=i;
            }
        }
        return ans;
    }
}