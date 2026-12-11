//Q. Display this AP 2, 5, 8, 11, .....
package Loops;

import java.util.Scanner;

public class ApSeriesPrint {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
           int n=input.nextInt();
//        for(int i=2; i<=3*n-1; i=i+3){  //nth tern is = a+(n-1)d
//            System.out.print(i+" ");
//
//        }
        int a=2, d=3;
        for(int i=1;i<=n;i++){
            System.out.print(a+" ");
            a=a+d;
        }
    }
}
