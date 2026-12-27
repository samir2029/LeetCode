class Solution {
    public int maxProfit(int[] prices) {

        int buy=prices[0];
        int  sell=prices[0];
        int profit=0;
        int length=prices.length;

        for(int i=0; i<length; i++){

            if(profit<sell-buy){
                profit=sell-buy;
            }

            if(buy>prices[i]){

                buy=prices[i];
                sell=prices[i];
            }

            if(sell<prices[i]){

                sell=prices[i];
            }

            if(profit<sell-buy){
                profit=sell-buy;
            }


        }

        return profit;
    }
}