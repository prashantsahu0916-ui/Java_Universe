package Recursion;

import java.util.Scanner;

public class PowerLinear06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a base: ");
        int a = input.nextInt();
        System.out.print("Enter a exponent: ");
        int b = input.nextInt();
        System.out.print(a+" raised to the power of "+b+" = "+pow(a,b));
    }
//    public static int pow(int a,int b){
//        if(b==0) return 1;               // TC = O(b)
//        return a*pow(a,b-1);
//    }

    // another method
    public static int pow(int a,int b){
        if(b==0) return 1;
        int call = pow(a , b/2);            // TC = log(b)
        if(b%2==0) return call*call;
        else return a*call*call;
    }
}
