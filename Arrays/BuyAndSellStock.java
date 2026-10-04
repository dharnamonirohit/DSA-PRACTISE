public class BuyAndSellStock {
    public static int calculateProfit(int arr[]){
        int n = arr.length;
        int buy = arr[0], profit = 0;
        for(int i = 1 ; i < n ; i++){
            if (arr[i] < buy){
                buy = arr[i];
            }
            profit = Math.max(arr[i] - buy,profit);     
        }
        return profit;
    }
    public static void main(String[] args) {
        int arr[] = {7,1,5,3,6,4};
        System.out.println(calculateProfit(arr));
    }
}
