class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String str=strs[i];
            char[] ch=str.toCharArray();
            Arrays.sort(ch);
            String sorted=new String(ch);
            if(map.containsKey(sorted)){
                List<String>l=map.get(sorted);
                l.add(str);
            }
            else{
                List<String>l=new ArrayList<>();
                l.add(str);
                map.put(sorted,l);
            }

        }
        List<List<String>>ans=new ArrayList<>();
        for(List<String>values:map.values()){
            ans.add(values);
        }
        return ans;
    }
    
}
