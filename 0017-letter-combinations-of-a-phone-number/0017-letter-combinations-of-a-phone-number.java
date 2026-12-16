class Solution {
    List<String> ans=new ArrayList<>();
    void generate(int n,String str,List<String> ques,int i){
        if(str.length()==n){
            ans.add(str);
            return;
        }
        if(i<ques.size()){
            String att=ques.get(i);
            for(int j=0;j<att.length();j++){
                generate(n,str+att.charAt(j),ques,i+1);
            }
            i--;
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> nums=Arrays.asList("abc","def","ghi","jkl","mno","pqrs","tuv","wxyz");
        List<String> ques=new ArrayList<>();
        for(int i=0;i<digits.length();i++){
            ques.add(nums.get(digits.charAt(i)-'0'-2));
        }
        //List<String> ans=new ArrayList<>();
        /*if(digits.length()==1){
            for(char ch:ques.get(0).toCharArray()){
                ans.add(ch+"");
            }
            return ans;
        }*/
        String str=ques.get(0);
        for(int i=0;i<str.length();i++){
            generate(digits.length(),str.charAt(i)+"",ques,1);
        }
        return ans;
    }
}