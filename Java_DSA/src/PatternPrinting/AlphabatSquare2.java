package PatternPrinting;

import java.util.Scanner;

public class AlphabatSquare2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of patter of Alphabat: ");
        int n= input.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                if(i%2 == 1) System.out.print((char)(96+i)+ " ");
                else System.out.print((char)(64+i)+ " ");
            }
            System.out.println();
        }
    }
}
