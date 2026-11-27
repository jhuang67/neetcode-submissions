class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> list = new HashSet<Integer>();

        for (int i: nums){
            if (!list.contains(i)){
                list.add(i);
            }
            else{
                return true;
            }
        }

        return false;
    }
}