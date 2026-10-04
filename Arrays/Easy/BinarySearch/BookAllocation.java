public class BookAllocation {
    static boolean isValid(int[] arr,int maxAllowedPages,int students){
        int s = 1 , pages = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] > maxAllowedPages) return false;
            if(pages + arr[i] <= maxAllowedPages){
                pages += arr[i];
            }else{
                s++;
                pages = arr[i];
            }
        }
        return s <= students;
    }    
    static int minpages(int[] arr,int m){
        if(m > arr.length) return -1;
        int max = Integer.MIN_VALUE , sum = 0;
        for(int i : arr){
            max = Math.max(max, i);
            sum += i;
        }
        int low = max , high = sum;
        int ans = 0;
        while(low <= high){
            int mid = (low+high)/2;
            if(isValid(arr, mid, m)){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {25,46,28,49,24};
        int students = 4;
        System.out.println(minpages(arr, students));
    }
}
