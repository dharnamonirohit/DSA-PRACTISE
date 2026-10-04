public class searchInRotatedArray{
    public static int searchRotatedArray(int[] arr, int target){
        int left = 0, right = arr.length - 1;
        
        while(left <= right){
            int mid = left + (right - left) / 2;
            
            if(arr[mid] == target){
                return mid;
            }
            
            // Check if left half is sorted
            if(arr[left] <= arr[mid]){
                // Check if target is in the sorted left half
                if(arr[left] <= target && target < arr[mid]){
                    right = mid - 1;
                }
                else{
                    left = mid + 1;
                }
            }
            // Right half must be sorted
            else{
                // Check if target is in the sorted right half
                if(arr[mid] < target && target <= arr[right]){
                    left = mid + 1;
                }
                else{
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
    
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,0,1,2};
        int target = 0;
        System.out.println(searchRotatedArray(arr, target)); // Output: 4
        
        target = 3;
        System.out.println(searchRotatedArray(arr, target)); // Output: -1
    }
}
