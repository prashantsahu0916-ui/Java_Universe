package If_else;

import java.util.Scanner;

public class AbsoluteValue {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = input.nextInt();
        if (num >= 0) System.out.println(num);
        else  System.out.println(-1 * num); // that is use for negative numbers


        //other way
        if (num < 0) num *= -1;

        System.out.println(num); // this is not part of if condition
    }
}
