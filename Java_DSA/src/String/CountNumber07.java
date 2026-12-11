package String;

import java.util.Scanner;

public class CountNumber07 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        String s = ""+n;    //"" this is a string of o length;
        System.out.println(s.length());
    }
}
