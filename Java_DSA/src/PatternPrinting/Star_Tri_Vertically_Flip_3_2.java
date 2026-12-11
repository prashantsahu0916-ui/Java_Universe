package PatternPrinting;

import java.util.Scanner;

public class Star_Tri_Vertically_Flip_3_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of star row triangle: ");
        int n=sc.nextInt();
//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=n; j++){
//              if ((i+j) <= n)  System.out.print(" "+" ");         //method 1
//              else System.out.print("* ");
//            }
//            System.out.println();
//        }

        for(int i=1; i<=n; i++) {
            for (int j = 1; j <=(n-i); j++) {
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

    }


}
