class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> s = new HashSet<Integer>();
        for (int i: nums){
            if (!s.isEmpty()){
                if (s.contains(i)){
                    return true;
                }
            }
            s.add(i);
        }

        return false;
    }
}