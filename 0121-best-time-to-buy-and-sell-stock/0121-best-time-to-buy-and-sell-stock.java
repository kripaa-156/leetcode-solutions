// class Solution {
//     public int maxProfit(int[] prices) {
//         int minprice=Integer.MAX_VALUE;
//         int maxprofit=0;
//         for(int price:prices){
//             if (price<minprice){
//                 minprice=price;
//             }
//             else{
//                 int profit=price-minprice;
//                 if (profit>maxprofit){
//                     maxprofit=profit;
//                 }
//             }
            
//         }
//         return maxprofit;
//     }
// }


class Solution {
    public int maxProfit(int[] prices){
        int profit=0;
        int low=prices[0];
        for(int i=0;i<prices.length;i++){
            if(profit<prices[i]-low){
                profit=prices[i]-low;
            }
            if(low>prices[i]){
                low=prices[i];
            }
        }
        return profit;
    }
}
