class Solution:
    def maxProfit(self, prices: List[int]) -> int:
 
        #instead of that, one pass can keep track of highest profit (index?) and then the lowest price 

        maxProfit = 0
        lowestPrice = float('inf')
        ## len -1 since we comp current with next? 
        for i in range(0, len(prices), 1):
            if prices[i] < lowestPrice:
                lowestPrice = prices[i]
            
            if (prices[i] - lowestPrice) > maxProfit:
                maxProfit = prices[i] - lowestPrice
        

        return maxProfit
            



        