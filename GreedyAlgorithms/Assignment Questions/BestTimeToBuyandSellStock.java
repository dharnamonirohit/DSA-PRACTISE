public class BestTimeToBuyandSellStock {
    public static void main(String[] args){
        int arr[] = {7,1,5,3,6,4};
        int buy = arr[0] ,  maxProfit = 0;
        for(int i = 1 ; i < arr.length ; i++){
            if(buy > arr[i]){
                buy = arr[i];
            }else{
                maxProfit = Math.max(arr[i] - buy, maxProfit);
            }
        }
        System.out.println(maxProfit);
    }
}