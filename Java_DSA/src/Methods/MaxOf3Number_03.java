package Methods;

import java.util.Scanner;

public class MaxOf3Number_03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number first: ");
        int a = input.nextInt();
        System.out.print("Enter a number second: ");
        int b = input.nextInt();
        System.out.print("Enter a number third: ");
        int c = input.nextInt();
        System.out.print(Math.max(Math.max(a, b), c));     //ek sath theeno nahi honge bsdk

    }
}
