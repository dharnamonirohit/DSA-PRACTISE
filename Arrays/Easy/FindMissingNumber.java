public class FindMissingNumber {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5};
        int N  = 5;

        int xor1 = 0 , xor2 = 0;
        for(int i = 0 ; i < arr.length ; i++){
            xor1 = xor1 ^ (i+1);                     //xor from 1 to N
            xor2 = xor2 ^ arr[i];                    //xor of all elements in array
        }
        xor1 = xor1 ^ N;

        System.out.println("Missing number is " +  (xor1 ^ xor2));

    }
}
