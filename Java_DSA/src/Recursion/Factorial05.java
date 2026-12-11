package Recursion;

import java.util.Scanner;

public class Factorial05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        System.out.println ( factorial(number));
    }
    public static int factorial(int number){
        if(number == 0) return 1;
       return  number*factorial(number-1);
    }
}
