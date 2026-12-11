package Loops;

import java.util.Scanner;

public class CompositeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        boolean flag= true;
        for (int i = 2; i <n; i++)
        {
            if( n%i == 0) {
                flag = false;
                break;
            }

        }
        if(n==1)System.out.println("Neither prime Nor composite");
        else if (flag==false)System.out.println(n+" is a composite number");
        else System.out.println(n+" is prime number");
    }
}
