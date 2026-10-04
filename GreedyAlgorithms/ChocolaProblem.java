import java.util.*;
public class ChocolaProblem {
    public static void main(String[] args) {
        int n = 4 , m = 6;
        Integer costVertical[] = {2,1,3,1,4};
        Integer costHorizontal[] = {4,1,2};
        Arrays.sort(costHorizontal,Collections.reverseOrder());
        Arrays.sort(costVertical, Collections.reverseOrder());

        int h = 0 , v = 0; // horizontal and vertical cuts
        int hp = 1 , vp = 1; // peices
        int cost = 0;

        while((h < costHorizontal.length) && (v < costVertical.length)){
            if(costHorizontal[h] >= costVertical[v]){
                cost += (costHorizontal[h] * vp);
                h++;
                hp++;
            }else{
                cost += (costVertical[v] * hp);
                v++;
                vp++;
            }
        }

        while(v < costVertical.length){
            cost += costVertical[v] * hp;
            v++;
            vp++;
        }
        while(h < costHorizontal.length){
            cost += costHorizontal[h] * vp;
            h++;
            hp++;
        }
        System.out.println(cost + " " + hp + " " + vp);
    }
    
}
