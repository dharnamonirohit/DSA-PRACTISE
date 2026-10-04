import java.util.*;
public class IndianCoins {
    public static void main(String[] args) {
        Integer coins[] = {1,2,5,10,20,50,100,500,2000};
        Arrays.sort(coins,Comparator.reverseOrder());
        int money = 590;
        int count = 0;
        for(int i = 0 ; i < coins.length ; i++){
            if(money >= coins[i]){
                while (money >= coins[i]) {
                    count++;
                    money -= coins[i];
                    System.out.print(coins[i] + " ");
                }
            }
            if(money == 0){
                break;
            }
        }
        System.out.println();
        System.out.println(count);

    }
}
