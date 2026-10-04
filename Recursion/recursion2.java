package Recursion;
public class recursion2 {
    public static void printPermutation(String str,String permutation){
        if(str.length()==0){
            System.out.println(permutation);
            return;
        }
        for(int i = 0 ; i < str.length() ; i++){
            char currChar = str.charAt(i);
            String newString = str.substring(0, i) + str.substring(i+1, str.length());
            printPermutation(newString, permutation+currChar);
        }
    }


    public static int countPaths(int i , int j , int n , int m){
        if(i == n || j == m){
            return 0;
        }
        if(i == n-1 && j == m-1){
            return 1;
        }
        int downPaths = countPaths(i+1, j, n ,m);
        int rightPaths = countPaths(i, j+1 , n , m);
        return downPaths + rightPaths;
    }

        public static int placeTiles(int n , int m){
        if(n < m){
            return 1;
        }
        if(m == n){
            return 2;
        }
        int verticalPlacements = placeTiles(n-m, m);
        int horizontalPlacements = placeTiles(n-1, m);
        return verticalPlacements + horizontalPlacements;
        
    }
    public static int noOfWays(int n){
        if( n <= 1){
            return 1;
        }
        int ways1 = noOfWays(n-1);
        int ways2 = (n-1) * noOfWays(n-2);
        return ways1 + ways2;
    }

     public static void main(String args[]){
        String str = "abc";
        printPermutation(str,"");
        int n = 3 , m = 3;
        int paths = countPaths(0, 0, n, m);
        System.out.println(paths); 
        int a = 4 , b = 2;
        int tiles = placeTiles(a, b);
        System.out.println(tiles);
        int c = 4;
        System.out.println(noOfWays(c));

        

    }
}
