package If_else;

import java.util.Scanner;

public class ForDigitNumber {
    public static void main(String[] args) {
        System.out.print("Enter a Number: ");
        Scanner input = new Scanner(System.in);
        int num;
        num = input.nextInt();

        if(num>999 && num<10000) System.out.print("Number is four digits");  //and(&&) Multiple condition, all condition must be true
        else System.out.println("Number is Not Fot digit");

           if(num%5 == 0 || num%3==0)System.out.print("Number is Divisible By 5 or 3");
           else System.out.print("Number is Not Divisible By 3 or 5");  // or(||) condition atleast one must be true






    }
}
