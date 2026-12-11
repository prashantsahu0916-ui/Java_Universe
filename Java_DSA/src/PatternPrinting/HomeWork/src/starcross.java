import java.util.Scanner;

public class starcross {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the first number: ");
        int m = sc.nextInt();
        int n = sc.nextInt();
        for (int i = 1; i <=m ; i++) {
            for (int j = 1; j <=n ; j++) {
                if(i==j || j==n+1-i ) {
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }

            }

            System.out.println();
        }
    }
}
