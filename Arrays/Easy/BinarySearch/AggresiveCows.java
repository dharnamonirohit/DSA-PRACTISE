import java.util.Arrays;

public class AggresiveCows {
    static boolean isValid(int[] arr,int min,int cows){
        int c = 1 , lastCowPosition = arr[0];
        for(int i = 1 ; i < arr.length ; i++){
            if((arr[i] - lastCowPosition) >= min){
                c++;
                lastCowPosition = arr[i];
            }
        }
        return c >= cows;
    }
    static int findDistance(int[] arr,int cows){
        int n = arr.length , ans = 0;
        int low = 1 ;
        Arrays.sort(arr);
        int high = arr[n-1] - arr[0];
        while(low <= high){
            int mid = (low + high)/2;
            if(isValid(arr, mid, cows)){
                ans = mid;
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {4,2,1,3,6};
        int cows = 2;
        System.out.println(findDistance(arr, cows));

    }
}
