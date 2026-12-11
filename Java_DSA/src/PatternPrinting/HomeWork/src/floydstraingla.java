import java.util.Scanner;

public class floydstraingla {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the first number: ");
        int n = sc.nextInt();
        int m = 1;
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=i ; j++) {
                    System.out.print(m++ +" " );


            }

            System.out.println();
        }
    }
}
