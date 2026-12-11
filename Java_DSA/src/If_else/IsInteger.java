package If_else;

import java.util.Scanner;

public class IsInteger {
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double num = input.nextDouble();
        if(num == (int)num)System.out.println("Number is Integer");
        else System.out.println("Number is Not Integer");

    }
}
