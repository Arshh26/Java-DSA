public class BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
        int result = buySell(prices);
        System.out.println(result);

    }

    public static int buySell(int[] prices) {
        int buy = prices[0];
        int maxProfit = 0;

        for(int i=1; i<prices.length; i++) {
            if(buy>prices[i]) {
                buy = prices[i];
            } else {
                maxProfit = Math.max(maxProfit, prices[i]-buy);
            }
        }
         return maxProfit;
    }
}
