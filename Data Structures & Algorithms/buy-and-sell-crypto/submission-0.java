class Solution {
    public int maxProfit(int[] prices) {
         int buy = 0;
         int sell = 1;
         int max = 0;

         while(sell < prices.length){
            int profit = prices[sell] - prices[buy];
            if(profit > 0){
                if(profit > max){
                    max = profit;
                }
                sell++;
            }
            else{
                buy = sell;
                sell++;
            }
         }
         return max;
    }
}
