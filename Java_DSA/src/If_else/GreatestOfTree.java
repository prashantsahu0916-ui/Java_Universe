package If_else;

import java.util.Scanner;

public class GreatestOfTree
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the first number  : ");
        int a=sc.nextInt();
        System.out.print("Enter the second number  : ");
        int b=sc.nextInt();
        System.out.print("Enter the third number  : ");
        int c=sc.nextInt();

        if(a>=b && a>=c)System.out.println(a);
        else if(b>=a && b>=c)System.out.println(b);
        else if(c>=a && c>=b)System.out.println(c);

        //Nested if else
        if(a>=b) {
            if (a >= c)
                System.out.println(a);
            else
                System.out.println(c);
        }
        else {
            if (b >= c)
                System.out.println(b);
            else
                System.out.println(c);
        }
    }
}

