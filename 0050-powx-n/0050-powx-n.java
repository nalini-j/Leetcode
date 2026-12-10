class Solution {
    double helper(double x,int n){
        if(n==0){
            return 1.0;
        }
        double subans=helper(x,n/2);
        double ans=subans*subans;
        if((n&1)==1){
            ans=ans*x;
        }
        return ans;
    }
    public double myPow(double x, int n) {
        /*double r=Math.pow(x,n);
        return r;*/
        if(n<0){
            n=n*-1;
            return 1/helper(x,n);
        }
        return helper(x,n);
    }
}