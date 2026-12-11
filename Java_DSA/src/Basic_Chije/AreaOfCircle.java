package Basic_Chije;

import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //for input
        System.out.print("Enter the radius of the circle:");

        double r = sc.nextDouble();
        System.out.println("The area of the circle is ");
        double a = r * r* 3.14;
        System.out.println(a);


    }
}
