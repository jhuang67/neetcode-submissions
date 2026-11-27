class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()){
            return false; 
        }

        HashMap<String, Integer> s1 = new HashMap<String, Integer>();
        HashMap<String, Integer> s2 = new HashMap<String, Integer>();

        for (int i = 0; i <s.length(); i++){
            String one = s.substring(i, i +1);
            String two = t.substring(i, i + 1);

            if (s1.containsKey(one)){
                s1.put(one, s1.get(one) + 1);
            }
            else{
                s1.put(one, 1);
            }
            if (s2.containsKey(two)){
                s2.put(two, s2.get(two) + 1);
            }
            else{
                s2.put(two, 1);
            }
        }

        return s1.equals(s2);
    }
}
