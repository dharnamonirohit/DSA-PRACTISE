package Functions;
public class functions {
    public static void primeOrNot(int a){
            for(int i = 2 ; i <= a-1 ; i++){
                if( a % i == 0){
                    System.out.println("not prime");
                    break;
                }
                else{
                    System.out.println("prime");
                    break;
                }
            }
        }
        public static void fibonacci(int n) {
            int f1 = 0 , f2 = 1 , f = 0;
            System.out.print(f1 + "," + f2);
            for(int i = 3 ; i <= n ; i++){
                f = f1 + f2;
                System.out.print("," + f);
                f1 = f2;
                f2 = f;
            }
        }
    

            
        
        public static int gcd(int a , int b){
            while(b != 0){
                    int r = a % b;
                    a = b;
                    b = r;
                }
                return a;
            }
 
        
                    
    public static void main(String[] args) {
        primeOrNot(8);
        int a = gcd(18,42);
        System.out.println(a);
        fibonacci(10);
    }


}
        
            

