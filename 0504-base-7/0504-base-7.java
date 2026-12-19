class Solution {
    public String convertToBase7(int num) {
        if(num==0){
            return "0";
        }
        int a=0;
        StringBuilder ans=new StringBuilder();
        int n=0;
        if(num<0){
            n=num;
            num=num*-1;
        }
        while(num>0){
            a=num%7;
            ans.append(a);
            num=num/7;
        }
        if(n<0){
            ans.append("-");
        }
        return ans.reverse().toString();
    }
}