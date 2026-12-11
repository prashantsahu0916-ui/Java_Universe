package Arrays;

import java.util.Scanner;

public class OutputI_input_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int [] arr = {1, 2 , 3, 4, 5,};
        int n = arr.length;  //index - 0 to n-1
        //output
        for(int i=0; i<n; i++){
            System.out.println(arr[i]+" ");
        }

        //input
        int[] karan = new int[7];
        //by default value array me 0 store hota hai array khali nai rahta

        for(int i=0; i<7; i++){
            System.out.println("Enter number: ");
            karan[i] = input.nextInt();
        }
        for(int i=0; i<7; i++){
            System.out.println(karan[i]+" ");
        }

    }
}
