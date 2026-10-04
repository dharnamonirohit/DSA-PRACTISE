public class advancedpatterns {
    public static void main(String[] args) {
        System.out.println("butterfly pattern");
        int n = 4;
        //upper part 
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print("*");
            }
            int spaces = 2 * (n-i);
            for(int j = 1 ; j <= spaces ; j++){
                System.out.print(" ");
            }
            for(int j = 1 ; j <= i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //lower part
        for(int i = n ; i >= 1 ; i--){
            for(int j = 1 ; j <= i ; j++){
                System.out.print("*");
            }
            int spaces = 2 * (n-i);
            for(int j = 1 ; j <= spaces ; j++){
                System.out.print(" ");
            }
            for(int j = 1 ; j <= i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("solid rhombus");
        int k = 5;
        for(int i = 1 ; i <= k ; i++){
            for(int j = 1 ; j <= k-i ; j++){
                System.out.print(" ");
            }
            for(int j = 1 ; j <= k ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("number pyramid");
        int a = 5;
        for(int i = 1 ; i <= a ; i++){
            for(int j = 1 ; j <= a-i ; j++){
                System.out.print(" ");
            }
            for(int j = 1 ; j <= i ; j++){
                System.out.print(i + " ");
            }
            System.out.println();
        }
        System.out.println("palindromic pattern");
        int b = 5;
        for(int i = 1 ; i <= b ; i++){
            for(int j = 1 ; j <= b-i ; j++){
                System.out.print(" ");
            }
            for(int j = i ; j >= 1 ; j--){
                System.out.print(j);
            }
            for(int j = 2 ; j <= i ; j++){
                System.out.print(j);
            }
            System.out.println();
        }
        System.out.println("diamond pattern");
        int c = 4;
        for(int i = 1 ; i <= c; i++){
            for(int j = 1; j <= c-i ; j++){
                System.out.print(" ");
            }
            for(int j = 1  ; j <= (2*i-1) ; j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
        for(int i = c ; i >= 1 ; i--){
            for(int j = 1; j <= c-i ; j++){
                System.out.print(" ");
            }
            for(int j = 1  ; j <= (2*i-1) ; j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}

