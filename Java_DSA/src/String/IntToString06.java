package String;

import java.util.Scanner;

public class IntToString06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n  = scan.nextInt();
//        String s = "";
//        s +=n;
        String s = Integer.toString(n);
        System.out.println(s);


    }
}
