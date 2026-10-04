public class RowsWithMaximum1s {
    static int lowerBound(int[] arr , int target){
        int n = arr.length;
        int low = 0 , high = n-1;
        int ans = n;
        while(low <= high){
            int mid = (low+high)/2;
            if(arr[mid] >= target){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[][] matrix = {{0,0,0},{0,0,1},{1,1,1}};    // rows are sorted 
        int max = 0 , index = -1;
        int n = matrix.length;
        for(int i = 0 ; i < n ; i++){
            int count = n - lowerBound(matrix[i],1);
            if(count > max){
                max = count;
                index = i;
            }
        }
        System.out.println(index);
        
        
    }
}
