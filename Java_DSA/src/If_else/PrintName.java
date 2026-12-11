package If_else;

import java.util.Scanner;

public class PrintName {
    public static void main(String[] args){
        System.out.print("Enter a Number : ");
        Scanner input = new Scanner(System.in);
        int n;
        n = input.nextInt();
        if(n%3 == 0 && n%5 != 0)System.out.println("Yogesh");  //priority matter
        else if(n%5 == 0 && n%3 != 0)System.out.println("prashant");
        else if(n%5 == 0 && n%3 == 0 )System.out.println("Om");
        else System.out.println("shrjal");
    }
}
