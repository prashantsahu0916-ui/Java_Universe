package If_else;

import java.util.Scanner;

public class SidesOfATringle {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter First Side: ");
        int a;
        a = input.nextInt();
        System.out.print("Enter 2nd Side: ");
        int b;
        b = input.nextInt();
        System.out.print("Enter 3rd Side: ");
        int c;
        c = input.nextInt();
        if(a+b>c && b+c>a && c+a>b)System.out.print("valid Tringle");
        else System.out.print("Invalid Tringle");
    }
}
