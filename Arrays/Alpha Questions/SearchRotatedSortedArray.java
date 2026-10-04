public class SearchRotatedSortedArray {
    public static int index(int[] arr, int target){
        int n = arr.length ;
        int left = 0 , right = n-1;
        while(left <= right){
            int mid = (left+right)/2;
            if(arr[mid] == target) return mid;
            if(arr[left] <= arr[mid]){
                if(target >= arr[left] && target < arr[mid]){
                    right = mid-1;
                }
                else{
                    left = mid+1;
                }
            }else{
                if (target > arr[mid] && target <= arr[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int nums[] = {4,5,6,7,0,1,2};
        System.out.println(index(nums, 2));
    }
}
