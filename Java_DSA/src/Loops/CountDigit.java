package Loops;

import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a Number :") ;
        int n = input.nextInt();
        if(n==0) n=2; // for 0 becouse when n = 0 than 1 digit numberd
        int count = 0;
        while (n != 0) {
            n = n / 10;
            count++;
        }
        System.out.print(count+": digit Number");
    }
    }