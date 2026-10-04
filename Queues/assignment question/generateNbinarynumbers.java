import java.util.*;
public class generateNbinarynumbers {
    static  ArrayList<String> generateBinary(int n) {
        ArrayList<String> result = new ArrayList<>();
        Queue<String> q = new LinkedList<>();
        q.add("1");
        while(n > 0){
            String s = q.poll();
            result.add(s);
            if(q.size() <= n){
                q.add(s + "0");
                q.add(s + "1");
            }
            n--;
        } 
        return result;
    }
    public static void main(String[] args) {
        int n = 6;
        ArrayList<String> binaries = generateBinary(n);

        for (String bin : binaries)
            System.out.print(bin + " ");
        System.out.println();
    }

    
}
