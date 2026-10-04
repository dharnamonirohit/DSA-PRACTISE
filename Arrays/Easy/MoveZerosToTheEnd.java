public class MoveZerosToTheEnd {
    public static void pushZerosToEnd(int arr[]){
        int n = arr.length;
        int j = -1;
        for(int i = 0 ; i < n ; i++){   // find out the first zero 
            if(arr[i] == 0){
                j=i;
                break;  
            }
        }
        if(j != -1){
        for(int i = j+1 ; i < n ; i++){
            if(arr[i] != 0){           // if its a non-zero number swap with zero
                int temp = arr[i];
                arr[i] = arr[j];    
                arr[j] = temp;
                j++;     //j will always point to a zero
            } 
        }
    }
    }
    public static void main(String[] args) {
        int[] arr = { 1, 2, 0, 4, 3, 0, 5, 0 };
        pushZerosToEnd(arr);

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
