import java.util.Stack;

public class MaxRectangularArea {
    public static void MaxArea(int arr[]){
        int maxArea = 0;
        int nextSmallerLeft[] = new int[arr.length];
        int nextSmallerRight[] = new int[arr.length];

        //next smaller right
        Stack<Integer> s = new Stack<>();
        for(int i = arr.length - 1 ; i >= 0 ; i--){
            while(!s.isEmpty() && arr[s.peek()] >= arr[i]){    // till you encounter a smaller element
                s.pop();
            }   
            if(s.isEmpty()){
                nextSmallerRight[i] = arr.length;
            }
            else{
                nextSmallerRight[i] = s.peek();
            }
            s.push(i);
        }
        //next smaller left
        s = new Stack<>();
        for (int i = 0; i < arr.length ; i++) {
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) { // till you encounter a smaller element
                s.pop();
            }
            if (s.isEmpty()) {
                nextSmallerLeft[i] = -1;
            } else {
                nextSmallerLeft[i] = s.peek();
            }
            s.push(i);
        }
        //area calculation
        for(int i = 0 ; i < arr.length ; i++){
            int height = arr[i];
            int width = nextSmallerRight[i] - nextSmallerLeft[i] - 1;
            int currarea = height * width;
            maxArea = Math.max(maxArea, currarea);
        }
        System.out.println("Area:- " + maxArea);
    }


    public static void main(String[] args) {
        int arr[] = {2,1,5,6,2,3};
        MaxArea(arr);

        
    }
}
