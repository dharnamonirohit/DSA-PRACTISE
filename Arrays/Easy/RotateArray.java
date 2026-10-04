class RotateArray{
    public static void reverse(int arr[], int start, int end) {
        while (start <= end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }
   
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7};
        int k = 3;
        rotate(nums,k);
        for(int i : nums){
            System.out.print(i + " ");
        }
        System.out.println();



        int[] arr = { 10,20,30,40,50,60,70};
        int n = arr.length;
        int[] temp = new int[k];
        for(int i = n-k ; i < n ; i++){
            temp[i-(n-k)] = arr[i];
        }
       

        for (int i = n - k - 1; i >= 0; i--) {
            arr[i + k] = arr[i];
        }
        
        for(int i = 0 ; i < k ; i++){
            arr[i] = temp[i];
        }
        for (int i : arr) {
            System.out.print(i + " ");
        }


    }

}