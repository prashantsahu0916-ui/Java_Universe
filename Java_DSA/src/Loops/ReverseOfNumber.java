package Loops;

import java.util.Scanner;

public class ReverseOfNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        while(n!=0){
            int reverse = n%10;
            n=n/10;
            System.out.print(reverse);
        }
    }
}
