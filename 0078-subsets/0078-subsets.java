class Solution {
    List<List<Integer>> ans =new ArrayList<>();
    List<Integer> subAns=new ArrayList<>();
    void generate(int[] nums,int st){
        ans.add(new ArrayList<>(subAns));
        if(st==nums.length){
            return;
        }
        for(int i=st;i<nums.length;i++){
            subAns.add(nums[i]);
            generate(nums,i+1);
            subAns.remove(subAns.size()-1);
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
        generate(nums,0);
        return ans;
    }
}