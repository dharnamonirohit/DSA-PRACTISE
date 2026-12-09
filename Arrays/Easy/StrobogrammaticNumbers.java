import java.util.HashMap;

public  class StrobogrammaticNumbers{
    public  static  boolean answer(String s){
        HashMap<Character,Character> map = new HashMap<>();
        map.put('0' , '0');
        map.put('1', '1');
        map.put('8', '8');
        map.put('6', '9');
        map.put('9', '6');

        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            char ch = s.charAt(left);
            if(map.containsKey(ch)){
                if(map.get(ch) == s.charAt(right)){
                    left++;
                    right--;
                }else{
                    return false;
                }
            }else{
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {
        String s = "198861";
        System.out.println(answer(s));
        
    }
}