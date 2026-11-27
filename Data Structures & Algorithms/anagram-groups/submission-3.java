class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for (String s: strs){
            char[] chArray = s.toCharArray();
            Arrays.sort(chArray);
            String temp = new String(chArray);

            if (map.containsKey(temp)){
                List<String> list = map.get(temp);
                list.add(s);
                map.put(temp, list);
            }else{
                List<String> list = new ArrayList<>();
                list.add(s);
                map.put(temp, list);
            }
        }

        return new ArrayList<>(map.values());
    }
}
