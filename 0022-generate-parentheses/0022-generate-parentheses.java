class Solution {
    List<String> list=new ArrayList<>();
    void generate(int n,int open,int close,String str){
        if(open==n && close==n){
            list.add(str);
            return;
        }
        if(open<n){
            open++;
            generate(n,open,close,str+"(");
            open--;
        }
        if(close<open){
            close++;
            generate(n,open,close,str+")");
            close--;
        }
    }
    public List<String> generateParenthesis(int n) {
        generate(n,0,0,"");
        return list;
    }
}