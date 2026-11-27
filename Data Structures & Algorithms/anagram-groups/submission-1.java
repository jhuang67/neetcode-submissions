class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> toRet = new ArrayList<>();
        String[] sorted = new String[strs.length];
        HashMap<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < strs.length; i++){
            String wo = strs[i];
            char[] word = wo.toCharArray();
            Arrays.sort(word);
            
            sorted[i] = new String(word);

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

        Set<String> keys = map.keySet();

        for (String key: keys){
            List<String> list = map.get(key); 
            toRet.add(list); 
        }

        // for (int j = 0; j < strs.length; j++){
        //     String s = sorted[j];

        //     if (s != null){
        //         List<String> list = new ArrayList<>();
        //         list.add(strs[j]);
        //         for (int k = j + 1; k < strs.length; k++){
        //             String s2 = sorted[k];

        //             if (s2 != null && s.equals(s2)){
        //                 list.add(strs[k]);
        //                 sorted[k] = null;
        //             }
        //         }

        //         toRet.add(list);
        //     }
        // }


        return toRet; 
    }
}
