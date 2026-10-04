
import java.util.Scanner;     
public class arrays {

    public static void reverse(int arr[]) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter size:- ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter array elements");
        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }
        //LINEAR SEARCH
        System.out.println("enter element to be found");
        int element = sc.nextInt();
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == element){
                System.out.println("index :- " + i);
                break;
            }
        }
        int numbers[] = {1,2,3,4,5,6};
        reverse(numbers);
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
        
    }
}
