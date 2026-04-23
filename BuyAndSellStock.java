public class BuyAndSellStock {

    public static int BuyAndSell(int []prices){
        int buyingprice=Integer.MAX_VALUE;
        int Maxprofit=0;
        for (int i=0;i<prices.length;i++){
            if(buyingprice<prices[i]){
                int profit=prices[i]-buyingprice;
                Maxprofit=Math.max(Maxprofit,profit);
            }
            else {
                buyingprice=prices[i];
            }
        }
        return Maxprofit;
    }

    public static void main(String[] args) {
        int [] prices={7,1,5,2,6,4};
        System.out.println(BuyAndSell(prices));

    }
}
