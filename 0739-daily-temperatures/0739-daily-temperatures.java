class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[temperatures.length];
        int k=temperatures.length-1;
        for(int i=temperatures.length-1;i>=0;i--){
            while(!st.isEmpty() && temperatures[st.peek()]<=temperatures[i]){
                st.pop();
            }
            if(st.isEmpty()){
                ans[k--]=0;
            }
            else{
                ans[k--]=st.peek()-i;
            }
            st.push(i);
        }
        return ans;
    }
}