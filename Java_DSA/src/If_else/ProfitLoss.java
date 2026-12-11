package If_else;

import java.util.Scanner;

public class ProfitLoss {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the selling price");
        int sp = input.nextInt();
        System.out.println("Enter the cost price");
        int cp = input.nextInt();

        if (sp > cp) System.out.println("profit " + (sp - cp));
        else if (sp == cp) System.out.println("noting loss orr profit");
        else System.out.println("loss :" +(cp-sp));

    }
}
