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
            int add = 1;
            int add2 = 1;
            if (map.containsKey(c)){
                add = map.get(c) + 1;
            }
            
            
            if (map2.containsKey(c2)){
                add2 = map2.get(c2) + 1;
            }

            map.put(c, add);
            map2.put(c2, add2);

        }
        
        System.out.println(map);
        System.out.println("\n" + map2);

        return map.equals(map2);
    }
}
