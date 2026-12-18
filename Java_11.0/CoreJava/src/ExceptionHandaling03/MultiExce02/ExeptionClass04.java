package ExceptionHandaling03.MultiExce02;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExeptionClass04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0 ,  b=0;
        int [] arr = {1,2,3,4,5};
        try {
            System.out.println("Enter the first number");
            a = sc.nextInt();
            System.out.println("Enter the second number");
            b = sc.nextInt();
            int c = a / b;
            System.out.println("div is :" + c);
            System.out.println("enter the array index to acces array acces ");
            int i  = sc.nextInt();
            System.out.println(" element is : " + arr[i]);
        }
        catch (Exception e) {
            System.out.println("Something Exception" + e.getMessage());
        }
    }
}
