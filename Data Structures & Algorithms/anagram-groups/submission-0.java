class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> toRet = new ArrayList<>();
        String[] sorted = new String[strs.length];
        
        for (int i = 0; i < strs.length; i++){
            String wo = strs[i];
            char[] word = wo.toCharArray();
            Arrays.sort(word);
            sorted[i] = new String(word);

        }


        for (int j = 0; j < strs.length; j++){
            String s = sorted[j];

            if (s != null){
                List<String> list = new ArrayList<>();
                list.add(strs[j]);
                for (int k = j + 1; k < strs.length; k++){
                    String s2 = sorted[k];

                    if (s2 != null && s.equals(s2)){
                        list.add(strs[k]);
                        sorted[k] = null;
                    }
                }

                toRet.add(list);
            }
        }


        return toRet; 
    }
}
