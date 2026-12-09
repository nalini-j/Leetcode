class Solution {
    public boolean checkIfExist(int[] arr) {
        /*for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i] == 2*arr[j] || arr[j] == 2*arr[i]){
                    return true;
                }
            }
        }
        return false;*/
        /*HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i]*2)){
                return true;
            }
            else if(arr[i]%2==0 && map.containsKey(arr[i]/2)){
                return true;
            }
            map.put(arr[i],i);
        }
        return false;*/
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i]*2)){
                return true;
            }
            else if(arr[i]%2==0 && set.contains(arr[i]/2)){
                return true;
            }
            set.add(arr[i]);
        }
        return false;
    }
}