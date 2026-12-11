package PatternPrinting;

import java.util.Scanner;

public class StarPlus {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row and colon of the rectangle");
        int m = sc.nextInt();
        int n = sc.nextInt();
        for( int i=1; i<=m; i++){
            for( int j=1; j<=n; j++){
                if(i==(m+1)/2 ||  j==(n+1)/2)    System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }

}

