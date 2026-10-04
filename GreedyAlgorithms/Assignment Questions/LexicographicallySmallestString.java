import java.util.*;
public class LexicographicallySmallestString {
    public static void main(String[] args) {
        int n = 5 , k = 42;
        char result[] = new char[n];
        int remaining = k-n;
        int add = 0;
        for(int i = n-1 ; i >= 0 ; i--){
            add = Math.min(25,remaining);
            result[i] = (char)('a' + add);
            remaining -= add;
        }
        for(char i : result){
            System.out.print(i);
        }
    }
    
}
