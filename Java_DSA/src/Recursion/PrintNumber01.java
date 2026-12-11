package Recursion;

import java.util.Scanner;

public class PrintNumber01 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        print(n);
    }
    public static void print(int n){
        if(n==0){
            return;
        }
        System.out.println(n);

    }
    //n to 1

}
