package If_else;

import java.util.Scanner;

public class TernaryOperator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = input.nextInt();

//        if(num%2 == 0)System.out.println("Even ");
//        else System.out.println("Odd ");

        // condition ? sach : jhoot;
        System.out.print(num+" is "+((num%2==0) ? "Even" : "Odd")); //ternary operator
  }



}
