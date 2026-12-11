package PatternPrinting;
import java.util.Scanner;

public class AlphabetSquare {
    public static void main(String []args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the value of a Alphabet: ");
        int n= input.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=0;j<n;j++){
                System.out.print((char)(j+65)+" ");
            }
            System.out.println();
        }
    }
}
