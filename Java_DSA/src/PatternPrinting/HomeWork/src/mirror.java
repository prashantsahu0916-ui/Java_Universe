import java.util.Scanner;

public class mirror {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the first number: ");
        int n = sc.nextInt();
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=n ; j++) {
                if((i+j)>n)
                    System.out.print("* ");
                else System.out.print(" + ");
            }

            System.out.println();
        }
    }
}
