class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        Arrays.sort(freq);
        Set<Character> set=new HashSet<>();
        for(char x:s.toCharArray()){
            set.add(x);
        }
        int d=set.size()-k;
        if(d<=0){
            return 0;
        }
        int c=0;
        int cnt=0;
        for(int i=0;i<26;i++){
            if(freq[i]>0 && cnt<d){
                c+=freq[i];
                cnt++;
            }
        }
        return c;
    }
}