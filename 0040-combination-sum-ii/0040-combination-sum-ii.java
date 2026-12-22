class Solution {
    //List<List<Integer>> ans=new ArrayList<>();
    List<Integer> subAns=new ArrayList<>();
    Set<List<Integer>> ans=new HashSet<>();
    void generate(int[] candidates,int t,int st){
        if(t==0){
            ans.add(new ArrayList<>(subAns));
            return;
        }
        if(t<0){
            return;
        }
        for(int i=st;i<candidates.length;i++){
            if(i > st && candidates[i] == candidates[i-1]){
                continue;
            }
                subAns.add(candidates[i]);
                generate(candidates,t-candidates[i],i+1);
                subAns.remove(subAns.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) 
    {
        Arrays.sort(candidates);
        generate(candidates,target,0);
        List<List<Integer>> fin=new ArrayList<>();
        for(List l:ans){
            fin.add(l);
        }
        return fin;
    }
}