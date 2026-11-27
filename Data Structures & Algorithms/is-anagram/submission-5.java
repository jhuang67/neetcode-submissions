class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()){
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            char c2 = t.charAt(i);

            if (map.containsKey(c)){
                map.put(c, map.get(c) + 1);
            }
            else{
                map.put(c, 1);
            }
            
            
            if (map2.containsKey(c2)){
                map2.put(c2, map2.get(c2) + 1);
            }
            else{
                map2.put(c2, 1);
            }

        }
        

        for (char key: map.keySet()){
            if (!map.get(key).equals(map2.get(key))){
                return false;
            }
        }

        return true;
    }
}
