class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        
        l, r = 0, 1 #l = buy r = sell
        maxP = 0

        while r < len(prices):
            profit = prices[r]- prices[l]
            maxP = max(maxP,profit)
            if prices[r] < prices[l]:
                l = r
                r +=1
            else:
                r+=1
        print(maxP)    
        return(maxP)
            

           
