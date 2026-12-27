class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        int l = 0;
        int r = 1;

        while(r<prices.length){
            int profit = prices[r]-prices[l];
            int res = Math.max(res,profit);

            if(prices[r]<prices[l]){
                l = r;
                r++;
            }
            else if(r <prices.length && prices[r]< prices[r+1]){
                r++;
            }


        }

        return res;
    }
}
