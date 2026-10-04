import java.util.HashMap;
import java.util.HashSet;


public class FindItenararyForTickets {
    static String getStart(HashMap<String,String> tickets){
        HashSet<String> set = new HashSet<>();
        for(String key : tickets.keySet()){
            set.add(tickets.get(key));
        }

        for (String key : tickets.keySet()) {
            if(set.contains(key) == false){
                return key;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        HashMap<String,String> tickets = new HashMap<>();
        tickets.put("Chennai", "Bengaluru");
        tickets.put("Mumbai", "Delhi");
        tickets.put("Goa", "Chennai");
        tickets.put("Delhi", "Goa");

        String start = getStart(tickets);
        System.out.print(start);

        for(String key : tickets.keySet()){
            System.out.print(" --> " + tickets.get(start));
            start = tickets.get(start);
        }
    }
}
