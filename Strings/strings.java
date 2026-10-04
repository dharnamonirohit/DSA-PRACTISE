import java.util.*;

public class strings {
    public static boolean checkPalindorme(String str) {
        for (int i = 0; i < str.length(); i++) {
            int n = str.length();
            if (str.charAt(i) != str.charAt(n - i - 1)) {
                return false;
            }
        }
        return true;
    }
    public static double getPath(String str){
        double x = 0, y = 0;
        for(int i = 0 ; i < str.length() ; i++){
            char dir = str.charAt(i);
            if(dir == 'N') y++;
            if(dir == 'S') y--;
            if(dir == 'E') x++;
            if(dir == 'W') x--;
        }
        double path = Math.sqrt((Math.pow(x,2)) + Math.pow(y,2));
        return path;
    }
    public static void main(String[] args) {
        // STRING BUILDER
        // StringBuilder sb = new StringBuilder("TONY");
        // System.out.println(sb);
        // System.out.println(sb.charAt(0));
        // sb.setCharAt(0,'P');
        // System.out.println(sb);
        // sb.insert(0, "S");
        // System.out.println(sb);
        // sb.delete(2,4);
        // System.out.println(sb);
        // sb.append("X");
        // System.out.println(sb);
        // //PRINTING THE STRING IN REVERSE 
        // for(int i = sb.length() - 1 ; i >= 0 ; i--){
        //     System.out.print(sb.charAt(i));
        // }
        // System.out.println("");
        // //REVERSING A STRING
        // for(int i = 0 ; i < sb.length()/2  ; i++){
        //     int front = i;
        //     int back = sb.length() - i - 1;
        //     char frontChar =  sb.charAt(front);
        //     char backChar = sb.charAt(back);
        //     sb.setCharAt(front, backChar);
        //     sb.setCharAt(back, frontChar);
        // }
        // System.out.println(sb);


        //ALPHA 
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println(name);
        System.out.println(name.length());
        String hero = "ironman";
        System.out.println(name + " " + hero);
        //PALINDROME 
        System.out.println(checkPalindorme(hero));
        //SHORTEST PATH
        String path = "WNEENESENNN";
        System.out.println(getPath(path));
        //str1.equals(str2);
        //str.substring(starting index , ending index); 0(n)
        //when made changes to a string , it creates a new copy everytime , increasing time complexity and causing inefficiency
        //when we want to make continuous changes to a string we use string builder
    }
}
