package ExceptionHandaling03.MultiExce02;

import java.util.InputMismatchException;
import java.util.Scanner;

public class DivideSumEx01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0 ,  b=0;
        try {
            System.out.println("Enter the first number");
            a = sc.nextInt();
            System.out.println("Enter the second number");
            b = sc.nextInt();
            int c = a / b;
            System.out.println("div is :" + c);
        }
        catch (ArithmeticException e) {
            System.out.println("Demoninator must not be 0 ");
        }
        catch (InputMismatchException e) {
            System.out.println("Input digit only  ");
            System.exit(0);
        }



        int d = a + b;
        System.out.println("sum is :" + d);
    }
}
