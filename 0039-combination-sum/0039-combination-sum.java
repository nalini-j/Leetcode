class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    List<Integer> subAns=new ArrayList<>();
    int sum(List<Integer> subAns){
        int s=0;
        for(int x:subAns){
            s+=x;
        }
        return s;
    }
    void generate(int[] candidates,int t,int st){
        if(sum(subAns)==t){
            ans.add(new ArrayList<>(subAns));
            return;
        }
        if(sum(subAns)>t){
            return;
        }
        for(int i=st;i<candidates.length;i++){
            if(candidates[i]>t){
                continue;
            }
            subAns.add(candidates[i]);
            generate(candidates,t,i);
            subAns.remove(subAns.size()-1);
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        generate(candidates,target,0);
        return ans;
    }
}