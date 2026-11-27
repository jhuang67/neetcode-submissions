class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < strs.length; i++){
            String wo = strs[i];
            char[] word = wo.toCharArray();
            Arrays.sort(word);
            
            String s = new String(word);
            
            if (map.containsKey(s)){
                List<String> toAdd = map.get(s);
                toAdd.add(strs[i]);
                map.put(s, toAdd);
            }
            else{
                List<String> toAdd = new ArrayList<>();
                toAdd.add(strs[i]);
                map.put(s,toAdd);
            }
        }

        return new ArrayList<>(map.values());
    }
}
