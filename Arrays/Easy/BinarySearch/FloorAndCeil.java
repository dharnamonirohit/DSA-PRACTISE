
public class FloorAndCeil {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        int x = 25;
        int floor = 0;   // largest number in arrays which is less than or equal to x
        int  ceil = 0;   // smallest number in arrays which is greater than or equal to x
        int n = arr.length;
        int st = 0 , end = n-1;

        while(st <= end){
            int mid = (st+end) / 2;
            if(arr[mid] >= x){
                ceil = arr[mid];
                end = mid-1;
            }else{
                st = mid + 1;
            }    
        }
        System.out.println("ceil:- " + ceil);
        st = 0 ; end = n-1;

        while (st <= end) {
            int mid = (st + end) / 2;
            if (arr[mid] <= x) {
                floor = arr[mid];
                st = mid + 1;
            } else {
                end = mid - 1;
            } 
    }
    System.out.println("floor :- " + floor);
}
}
