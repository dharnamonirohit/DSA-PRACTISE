import java.util.*;
public class ReverseAstring {
    public static String reverseString(String str){
        Stack<Character> s = new Stack<>();
        int i = 0;
        while(i < str.length()){
            char curr = str.charAt(i);
            s.push(curr);
            i++;
        }
        StringBuilder result = new StringBuilder();
        while(!s.isEmpty()) {
            char ch = s.pop();
            result.append(ch);  
        }
        return result.toString();
    }
    public static void main(String[] args) {
        String str = "Rohit";
        String result = reverseString(str);
        System.out.println(result);
    }
}
