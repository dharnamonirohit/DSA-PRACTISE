public class SplitArrayLargestSum {
    public static boolean isValid(int arr[], int k , int n , int mid){
        int elements = 0 , subArrays = 1;
        for(int i = 0 ; i < n ; i++){
            if(arr[i] + elements <= mid){
                elements += arr[i];
            }
            else{
                subArrays++;
                elements = arr[i];
            }
        }
        return subArrays <= k;
    }
    public static void main(String[] args) {
        int[] nums =  {7,2,5,10,8};
        int n = nums.length;
        int k = 2;
        int sum = 0 , ans = 0 , max = nums[0];
        for(int i = 0 ; i < n ; i++){
            sum += nums[i];
            max = nums[i] > max ? nums[i] : max;
        }
        int st = max , end = sum;
        while(st <= end){
            int mid = (st+end) / 2;
            if(isValid(nums,k,n,mid)){
                ans = mid;
                end = mid-1;
            }
            else{
                st = mid + 1;
            }
        }
        System.out.println(ans);

    }
}
