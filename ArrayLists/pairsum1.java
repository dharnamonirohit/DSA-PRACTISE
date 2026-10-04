import java.util.ArrayList;

public class pairsum1 {
    public static boolean pairSum1(ArrayList<Integer> list , int target){
        int lp = 0 , rp = list.size() - 1 ;
        while(lp < rp){
            int pairSum = list.get(lp) + list.get(rp);
            if(pairSum > target){
                rp--;
            }
            else if(pairSum < target){
                lp++;
            }
            else{
                return true;
            }
        }
        return false;

    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1); list.add(2); list.add(3); list.add(4); list.add(5); list.add(6);
        int target = 5;
        System.out.println(pairSum1(list,target));
    }
    
}
