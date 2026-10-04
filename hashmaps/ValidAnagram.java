import java.util.HashMap;

public class ValidAnagram {
    static boolean answer(String s , String t){
        int n1 = s.length();
        int n2 = t.length();
        if(n1 != n2) return false;

        HashMap<Character,Integer>  map = new HashMap<>();

        for(char c : s.toCharArray()){                //store charcaters and their frequency
            map.put(c, map.getOrDefault(c, 0)+1);
        }

        for(char c : t.toCharArray()){              //iterate through second string and if character is found reduce the frequency
            if(map.get(c) != null){
                if(map.get(c) == 1){
                    map.remove(c);
                }else{
                    map.put(c, map.get(c)-1);
                }
            }
        }
        return map.isEmpty();                  // map is empty , it is a valid anagram.
    }

    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";
        System.out.println(answer(s, t));       // both should have same length , same number of alphabets 
        

    }
}
