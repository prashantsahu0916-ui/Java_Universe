package If_else;

import java.util.Scanner;

public class TernaryInVariable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();

        int prasun = (num>=0) ? 100 : 0;
       System.out.println(prasun);
    }
}
