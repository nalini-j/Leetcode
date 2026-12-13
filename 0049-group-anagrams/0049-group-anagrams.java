class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String s=strs[i];
            char[] arr=s.toCharArray();
            Arrays.sort(arr);
            String newStr=new String(arr);

            if(map.containsKey(newStr)){
                List<String> l=map.get(newStr);
                l.add(s);
            }
            else{
                List<String> l=new ArrayList<>();
                l.add(s);
                map.put(newStr,l);
            }
        }
        List<List<String>> list=new ArrayList<>();
        for(String key:map.keySet()){
            list.add(map.get(key));
        }
        return list;
    }
}