class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<edges.length;i++){
            int[] arr=edges[i];
            for(int j=0;j<arr.length;j++){
                map.put(arr[j],map.getOrDefault(arr[j],0)+1);
            }
        }
        for(int x:map.keySet()){
            if(map.get(x)==edges.length){
                return x;
            }
        }
        return 0;
    }
}