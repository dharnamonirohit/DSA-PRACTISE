import java.util.*;

public class lonelyNumber {
    public static ArrayList<Integer> lonelyNumbers(ArrayList<Integer> list){
        ArrayList<Integer> numbers = new ArrayList<>();
        int size = list.size();
          boolean lonely;
         if(list.get(0) == list.get(0) + 1 || list.get(0) == list.get(0) - 1) {
            lonely = false;
            
                
        }
        if(list.get(size-1) == list.get(size-1) + 1 || list.get(size-1) == list.get(size-1) - 1){
            lonely = false;
        
        }
        for(int i = 1 ; i < list.size() -1 ; i++){
            if((list.get(i+1) == (list.get(i) + 1) || list.get(i+1) == (list.get(i) - 1)) || (list.get(i-1) == list.get(i) + 1 || list.get(i-1) == (list.get(i) - 1))){
                lonely = false;
            }
        }
        if(lonely){
            numbers.add(list.get(i));
        }

        return numbers;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10); list.add(6); list.add(5); list.add(8);
        ArrayList<Integer> answer = new ArrayList<>();
        answer = lonelyNumbers(list);
        System.out.println(answer);

    }
}
