class Solution {
    public int maxVowels(String s, int k) {
        int c=0;
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                c++;
            }
        }
        int max=c;
        int j=0;
        for(int i=k;i<s.length();i++){
            char x=s.charAt(i);
            char ch=s.charAt(j);

            if(x=='a' || x=='e' || x=='i' || x=='o' || x=='u'){
                c++;
            }

            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                c--;
            }

            max=Math.max(max,c);
            j++;
        }
        return max;
    }
}