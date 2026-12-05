class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double window_sum=0.0;
        for(int i=0;i<k;i++){
            window_sum+=nums[i];
        }
        double max_sum=window_sum/k;
        for(int i=k;i<nums.length;i++){
            window_sum+=nums[i]-nums[i-k];
            if(window_sum/k > max_sum){
                max_sum=window_sum/k;
            }
        }
        return max_sum;
    }
}