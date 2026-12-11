package Loops;

import java.util.Scanner;

public class PowerLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two number: ");
        int a = input.nextInt();
        int b = input.nextInt();
        int  power = 1;
        for(int i=1;i<=b;i++)
        {
            power = power * a;
        }
        System.out.print(power);
    }
}
