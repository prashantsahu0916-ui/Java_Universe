package Loops;

import java.util.Scanner;

public class SumOfDigit {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a Number :");
        int n = input.nextInt();
        int sum=0;
        if(n<0) n=-n;
        while (n != 0){
            sum += n%10;
            n/=10;

        }
            System.out.print(":The sum is " + sum);



    }
}
