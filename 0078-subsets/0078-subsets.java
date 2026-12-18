class Solution {
    List<List<Integer>> ans =new ArrayList<>();
    //List<Integer> subAns;
    void generate(int[] nums,int i,int size){
        for(int j=0;j<size;j++){
            List<Integer> subAns=new ArrayList<>(ans.get(j));
            subAns.add(nums[i]);
            ans.add(subAns);
        }
        if(i<nums.length-1){
            generate(nums,i+1,ans.size());
            return;
        }
    }
    public List<List<Integer>> subsets(int[] nums) {
        /*List<List<Integer>> list = new ArrayList<>();
        List<Integer> row =new ArrayList<>();
        list.add(row);
        for(int i=0;i<nums.length;i++){
            int size=list.size();
            for(int j=0;j<size;j++){
                List<Integer> temp=new ArrayList<>(list.get(j));
                temp.add(nums[i]);
                list.add(temp);
            }
        }
        return list;*/
        ans.add(new ArrayList<>());
        generate(nums,0,ans.size());
        return ans;
    }
}