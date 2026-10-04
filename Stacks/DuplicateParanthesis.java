import java.util.*;
public class DuplicateParanthesis {
    public static boolean isValid(String str){
        Stack<Character> s = new Stack<>();
        for(char ch : str.toCharArray()){
            if(ch == ')'){
                int count = 0;
                while(s.peek() != '('){          //till you encounter ( , count the no of operands and operators 
                    s.pop();              
                    count++;
                }
                if(count < 1){                 //if count is 0 , ie there are no operands between paranthesis - ()
                    return true;               //it has duplicate parenthesis.
                }else{
                    s.pop();  // the opening brace "("
                }
            }else{
                s.push(ch);            //push ( , operands , operators
            }
        }   
        return false;      // it does not have duplicate parenthesis.
    }

    public static void main(String[] args) {
        String str = "((a+b)+(c+d))";
        String str2 = "((a+b))";
        System.out.println(isValid(str));
        System.out.println(isValid(str2));


        
    }
}
//i have to check if there are operands or operators that existes between a opening brace and closing brace , if there exists return false else true