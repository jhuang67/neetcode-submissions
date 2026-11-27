class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        for (int i = 0; i < nums.length; i++){
            int curKey = nums[i];
            map.merge(curKey, 1, Integer::sum);
            int add = map.get(curKey);            
        }

        for (int key: map.keySet()){
            int value = map.get(key);
            int[] entry = new int[]{key, value};
            if (queue.isEmpty() || queue.size() < k ){
                queue.add(entry);
            }

            else{
                if (value > queue.peek()[1]){
                    queue.remove();
                    queue.add(entry);
                }
            }
        }
       
        int[] toRet = new int[k];
        int i = 0;

        while(!queue.isEmpty()){
            toRet[i] = queue.remove()[0];
            i++;
        }

        return toRet;
    }
}
