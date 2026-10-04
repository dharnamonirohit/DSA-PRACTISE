import java.util.ArrayList;

//x % n = a  , where a exits between 0 to n-1

public class pairsum2 {
    public static boolean pairSum2(ArrayList<Integer> list , int target){
        int pivot = -1 , n = list.size();
        for(int i = 0 ; i < n-1 ; i++){
            if(list.get(i) > list.get(i+1)){    
                pivot = i;
                break;
            }
        }
        int lp = pivot + 1 , rp = pivot;
        while(lp !=  rp){
            int pairSum = list.get(lp) + list.get(rp);
            if(pairSum == target){
                return true;
            }
            if(pairSum > target){
                rp = (n + rp - 1) % n;

            }
            else{
                lp = (lp+1) % n;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11); list.add(15); list.add(6); list.add(8); list.add(9); list.add(10);
        int target = 16;
        System.out.println(pairSum2(list, target));
    }
}
