package Recursion;
import java.util.HashSet;

public class recursion{
    public static int printSum(int n){
        if(n==0){
            return 0;
        }
        else{
            return n + printSum(n-1);
        }
    }
    public static int fibonnaci(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        else{
            return fibonnaci(n-1) + fibonnaci(n-2);
        }
    }
    public static void fibonacci(int a , int b , int n){
        if(n == 0){
            return;
        }
        int c = a + b;
        System.out.print(c + " ");
        fibonacci(b, c, n-1);
    }
    public static int calcPow(int x , int n){  //stack heigth - logn
        if(n == 0){
            return 1;
        }
        if(x == 0){
            return 0;
        }
        if(n % 2 == 0){
            return calcPow(x, n/2) * calcPow(x,n/2);
        }
        else{
            return calcPow(x,n/2) * calcPow(x, n/2) * x;
        }
    }
    public static void towerofHanoi(int n ,String source,String helper,String destination){ //O(n^2) 
        if(n == 1){
            System.out.println("Transfer disk" + n + " from " + source + " to " + destination);
            return;
        }
        towerofHanoi(n-1, source,destination,helper);
        System.out.println("Transfer disk" + n + " from " + source + " to " + destination );
        towerofHanoi(n-1, helper, source, destination);

    }
    public static void stringReverse(String string,int n){
        if(n == 0){
            System.out.println(string.charAt(n));
            return;
        }
        else{
            System.out.print(string.charAt(n));
            stringReverse(string, n-1);
        }

    }


    public static boolean isSorted(int arr[],int idx){
        if(idx == arr.length-1 ){
            return true;
        }
        if(arr[idx] >= arr[idx+1]){
            return false;
        }
        else{
            return isSorted(arr, idx+1);
        }
    }
    public static void moveAllX(String str,int idx,int count,String newstring){
        if(idx == str.length()){
            for(int i = 0 ; i <= count ; i++){
                newstring += 'x';
            }
            System.out.println(newstring);
            return;
        }

        char currentChar = str.charAt(idx);
        if(currentChar == 'x'){
            count++;
            moveAllX(str, idx+1, count, newstring);
        }
        else{
            newstring += currentChar;
            moveAllX(str, idx+1, count, newstring);

        }
    }


    public static boolean[] map = new boolean[26]; // values are inintialised to false 
    public static void removeDuplicates(String str,String newString,int idx){
        if(idx == str.length()){
            System.out.println(newString);
            return;

        }
        char currentChar = str.charAt(idx);
        if (map[currentChar - 'a']){
            removeDuplicates(str, newString, idx+1);
        }   // Checks if the character has been seen before// If true, skip (duplicate)
         else {      // If false, add to newString and mark as seen
            newString += currentChar;
            map[currentChar - 'a'] = true;
            removeDuplicates(str, newString, idx+1);
        }
    }

    public static void printSubsequences(String str) {
        helper(str, "", 0);
    }

    private static void helper(String str, String current, int index) {
        if (index == str.length()) {
            System.out.println(current);
            return;
        }
        // Include the current character
        helper(str, current + str.charAt(index), index + 1);
        // Exclude the current character
        helper(str, current, index + 1);
    }
    public static void uniqueSubsequences(String str, int idx , String newString , HashSet<String> set){
        if(idx == str.length()){
            if(set.contains(newString)){
                return;
            }
            else{
                System.out.println(newString);
                set.add(newString);
                return;
            }
        }
        char currentChar = str.charAt(idx);
        uniqueSubsequences(str, idx+1, newString+currentChar, set);
        uniqueSubsequences(str, idx+1, newString, set);
    }

    public static String[] keypad = {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};


    public static void printCombination(String str,int idx , String Combination){
        if(idx == str.length()){
            System.out.println(Combination);
            return;
        }
        char currentChar = str.charAt(idx);
        String mapping = keypad[currentChar - '0'];
        for(int i = 0 ; i < mapping.length() ; i++){
            printCombination(str, idx+1, Combination+mapping.charAt(i));
        }
    }

    


    
    public static void main(String[] args) {
        System.out.println(printSum(10));

        int n = 8;
        System.out.print(0 + " " + 1 + " ");
        for(int i = 1 ; i <= n-2 ; i++){
        System.out.print(fibonnaci(i) + " ");
        }
        System.out.println("");
        System.out.print(0 + " " + 1 + " ");
        fibonacci(0,1,n-2);

        System.out.println();
        System.out.println(calcPow(2, n));

        int a = 4;
        towerofHanoi(a,"source","helper","destination");

        String string = "Rohit";
        stringReverse(string,string.length() -1);

        String string1 = "abaacdaefaah";
        char character = 'a';
        int first = -1 , last = -1;

        for(int i = 0 ; i < string1.length() ; i++){
            if(string1.charAt(i) == character){
                if(first == -1){
                    first = i;
                }
                else{
                    last = i;
                }
            }
        }

        System.out.println("first occurence:- " + first + " last occurence:- " + last);
        int arr[] = {1,2,3,4};
        System.out.println(isSorted(arr,0));

        String str = "abbacdab";
        moveAllX(str,0,0,"");

        removeDuplicates(str,"",0);

        String str1 = "abc";
        printSubsequences(str1);

        System.out.println("unique subsequences");
        String str2 = "aaa";
        HashSet<String> set= new HashSet<>();
        uniqueSubsequences(str2, 0, "", set);

      String str3 = "23";
      printCombination(str3,0,""); 



    }

}