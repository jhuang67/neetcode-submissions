class Solution {
    public int maxProfit(int[] prices) {
       int prof = 0;

        for (int i = 0; i < prices.length; i++){
            int cost = prices[i];

           
            for (int k = prices.length-1; k > i; k--){
                if (prices[k] - cost > prof){
                    prof = prices[k] - cost;
          

                }
            }
        }

        return prof;
    }
}
