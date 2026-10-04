import java.util.*;

public class ActivitySelection {
    public static void main(String[] args) {
        int start[] = {1,3,0,5,8,5};
        int end[] = {2,4,6,7,9,9};

        //if the arrays are sorted 
        ArrayList<Integer> answer = new ArrayList<>();
        int maxAct = 1;
        int lastEnd = end[0];
        answer.add(0);

        for(int i = 1 ; i < end.length ; i++){
            if(start[i] >= lastEnd){
            maxAct++;
            answer.add(i);
            lastEnd = end[i];
            }
        }

        for(int i = 0 ; i < answer.size() ; i++){
            System.out.println("A" + answer.get(i));
        }

        System.out.println("No of Activities:- " + maxAct);

        //if the arrays are not sorted
        int activities[][] = new int[start.length][3];
        for(int i = 0 ; i < start.length ; i++){
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }
        int max = 1;
        int lastend = activities[0][2];

        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(activities[0][0]);

        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));

        for (int i = 1; i < end.length; i++) {
            if (activities[i][1] >= lastend) {
                max++;
                ans.add(i);
                lastend = activities[i][1];
            }
        }

        for (int i = 0; i < ans.size(); i++) {
            System.out.println("A" + ans.get(i));
        }

        System.out.println("No of Activities:- " + max);



        

        


    }
}