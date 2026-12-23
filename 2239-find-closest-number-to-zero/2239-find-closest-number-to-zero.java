class Solution {
    public int findClosestNumber(int[] nums) {
        int c=100000;
        int idx=0;
        for(int i=0;i<nums.length;i++){
            int a=Math.abs(nums[i]-0);
            if(a<=c){
                if(a==c && nums[idx]>nums[i]){
                    idx=idx;
                }
                else{
                    idx=i;
                }
                c=a;
            }
        }
        return nums[idx];
    }
}