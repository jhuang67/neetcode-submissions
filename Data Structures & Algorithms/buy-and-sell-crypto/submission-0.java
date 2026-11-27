class Solution {
    public int maxProfit(int[] prices) {
       int prof = 0;

        for (int i = 0; i < prices.length; i++){
            int cost = prices[i];

            System.out.println("Price is: " + cost + " at " + i);
            // for (int j = 0; j < i; j++){
            //     if (cost - prices[j] > prof){
            //         prof = cost - prices[j];
            //         System.out.println("UPDATED!"  + prof + " index " + j);
            //     }
            // }

            for (int k = prices.length-1; k > i; k--){
                if (prices[k] - cost > prof){
                    prof = prices[k] - cost;
                    System.out.println("UPDATED!  index " + k);
                    System.out.println("cost " + cost + " p " + prices[k]);

                }
            }
        }

        return prof;
    }
}
