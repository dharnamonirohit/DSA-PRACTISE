import java.util.*;

public class container {

    public static int maxContainer(ArrayList<Integer> height){
        int lp = 0 , rp = height.size() - 1 , maxArea = 0;
        while(lp < rp){
            //calaculation of area 
            int minHeight = Math.min(height.get(lp) , height.get(rp));
            int width = rp - lp;
            int area = minHeight * width;
            maxArea = Math.max(maxArea, area);
            // moving the pointers - the less height side of the container is the deciding factor of the area , when calculating the minheight
            if(height.get(lp) > height.get(rp)){
                rp--;
            }
            else{
                lp++;
            }
        }
        return maxArea;
    }
    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1); height.add(8); height.add(6); height.add(2); height.add(5); height.add(4); height.add(8); height.add(3); height.add(7);
        System.out.println(height);
        System.out.println("conatiner with most water:- " + maxContainer(height));

    }
}
