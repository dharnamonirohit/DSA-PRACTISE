import java.util.*;
public class ValidParanthesis {
    public static boolean isValid(String str){
        Stack<Character> s = new Stack<>();
        for(char c : str.toCharArray()){
            if(c == '(' || c == '[' || c == '{'){
                s.push(c);
            }
            else{
                if(s.isEmpty()){
                    return false;
                }
                else{
                    char top = s.pop();
                    if( (c == ')' && top != '(') || (c == ']' && top != '[') || (c == '}' && top != '{') ){
                        return false;
                    }
                }
            }
        }
        return s.isEmpty();
    }

    public static void main(String[] args) {
        String s1 = "({[]})";
        String s2 = "(]";
        String s3 = "()[]{}";

        System.out.println(isValid(s1)); 
        System.out.println(isValid(s2)); 
        System.out.println(isValid(s3)); 
        
    }
}

//t.c - O(n)