package ExceptionHandaling03.Basics01;

import java.util.Scanner;

public class DividAndSum01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a , b;
        System.out.println("Enter the first number");
        a = sc.nextInt();
        System.out.println("Enter the second number");
        b = sc.nextInt();
        // if user gives 10 and 0 code terminate
        int c = a / b;
        System.out.println("div is :" + c);
        // 10 + 0 is possible but won't run
        int d = a + b;
        System.out.println("sum is :" + d);
    }
}
