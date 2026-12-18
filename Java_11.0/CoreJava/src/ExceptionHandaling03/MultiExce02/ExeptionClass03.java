package ExceptionHandaling03.MultiExce02;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExeptionClass03 {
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
        catch (Exception e) {
            System.out.println("Something Exception");
        }
    }
}
