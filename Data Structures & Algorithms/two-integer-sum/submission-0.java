class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        int[] toRet = new int[2];
        for (int i = 0; i < nums.length; i++){
            if (!map.isEmpty()){
                if (map.containsKey(target - nums[i])){
                    
                  toRet[0] = map.get(target - nums[i]);
                  toRet[1] = i;
                  break;
                }
            }
            map.put(nums[i], i);

        }
            return toRet;

    }
}
