import java.util.*;
public class NextGreaterElement {
    public static void nextGreater(int arr[],int greater[]){
        Stack<Integer> s = new Stack<>();
        int n = arr.length;
        for(int i = arr.length - 1 ; i >= 0 ; i--){
            while(!s.empty() && arr[i] >=  arr[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                greater[i] = -1;
            }else{
                greater[i] = arr[s.peek()];
            }
            s.push(i);
        }
    }
    public static void main(String[] args) {
        int arr[] = {6,8,0,1,3};
        int greater[] = new int[arr.length];
        nextGreater(arr,greater);
        for(int i = 0 ; i < arr.length ; i++){
            System.out.println(greater[i]);
        }
    }
}


//NEXT GREATER AT LEFT SIDE  - for(int i = 0 ; i < n ; i++)
//NEXT SMALLEST IN RIGHT SIDE - while(!s.empty() && arr[s.peek()] >= arr[i])
//NEXT SMALLEST IN LEFT SIDE - for(int i = 0 ; i < n ; i++) , while(!s.empty() && arr[s.peek()] >= arr[i])
