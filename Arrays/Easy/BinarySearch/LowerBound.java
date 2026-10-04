
public class LowerBound {
    public static void main(String[] args) {
        int[] arr = {1,2,3,3,5,5,8,11,11};
        int target = 5;
        int n = arr.length;
        int st = 0 , end = n-1;
        int ans = arr[n-1];
        //Lower Bound      -- smallest index where the element is greater than or equal to target
        while(st <= end){
            int mid = (st + end) / 2;
            if(arr[mid] >= target){
                ans = mid;
                end = mid-1;
            }else{
                st = mid+1;
            }
        }
        System.out.println(ans);

        //Upper Bound --  smallest index where the element is greater than  target 
        st = 0 ;  end = n-1;
        int a = 0;
        while (st <= end) {
            int mid = (st + end) / 2;
            if (arr[mid] > target) {
                a = mid;
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }
        System.out.println(a);
    }
}
