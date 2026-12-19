class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    List<Integer> subAns=new ArrayList<>();
    void generate(int[] arr,int st,int k){
        if(subAns.size()==k){
            ans.add(new ArrayList<>(subAns));
            return;
        }
        for(int i=st;i<arr.length;i++){
            subAns.add(arr[i]);
            generate(arr,i+1,k);
            subAns.remove(subAns.size()-1);
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        int arr[]=new int[n];
        for(int i=1;i<=n;i++){
            arr[i-1]=i;
        }
        generate(arr,0,k);
        return ans;
    }
}