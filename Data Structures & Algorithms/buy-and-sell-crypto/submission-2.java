class Solution {
    public int maxProfit(int[] prices) {
       int prof = 0;
        for (int i = 0; i < prices.length; i++){
            for (int k = prices.length-1; k > i; k--){
                if (prices[k] - prices[i] > prof){
                    prof = prices[k] - prices[i];
                }
            }
        }

        return prof;
    }
}
