public class bits {
    public static void main(String[] args) {
        int n = 5;
        int pos = 3;
        //get-bit
        int bitMask = 1 << pos;
        if((bitMask & n)==0){
            System.out.println("zero");
        }
        else{
            System.out.println("one");
        }
        //set-bit
        System.out.println(bitMask | n);
    }
}
