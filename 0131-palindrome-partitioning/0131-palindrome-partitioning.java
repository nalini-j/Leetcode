class Solution {
    List<List<String>> ans=new ArrayList<>();
    List<String> Subans=new ArrayList<>();
    boolean isPalin(String s){
        StringBuilder sb=new StringBuilder(s).reverse();
        if(sb.toString().equals(s)){
            return true;
        }
        return false;

    }
    void generate(String s,int st){
        if(st==s.length()){
            ans.add(new ArrayList<>(Subans));
            return;
        }
        for(int i=st;i<s.length();i++){
            if(isPalin(s.substring(st,i+1))){
                Subans.add(s.substring(st,i+1));
                generate(s,i+1);
                Subans.remove(Subans.size()-1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        generate(s,0);
        return ans;
    }
}