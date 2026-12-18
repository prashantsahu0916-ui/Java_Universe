package ExceptionHandaling03.Basics01;

import java.util.Scanner;

public class DividAndSum02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a , b;
        System.out.println("Enter the first number");
        a = sc.nextInt();
        System.out.println("Enter the second number");
        b = sc.nextInt();
        try {
            int c = a / b;
            System.out.println("div is :" + c);
        }
        catch (ArithmeticException e) {
            System.out.println("Please don't enter 0 as demoninator");
        }
        int d = a + b;
        System.out.println("sum is :" + d);
    }
}
