package Recursion;

import java.util.Scanner;

public class OneToN02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
//        print(1, n);
        print(n);

    }
//    public static void print(int a, int n) {
//        if (a>n) {
//            return;
//
//        }
//        System.out.println(a);
//        print(a+1, n);
//  }
    // method 2
public static void print(int n){
        if(n==0){
            return;
        }
        print(n-1);
        System.out.println(n);
}

}