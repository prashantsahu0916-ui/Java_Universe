package Arrays;

import java.util.Scanner;

public class Sum_Of_arry04 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the array size");
        int n = scan.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter the elements of the array");
        for(int i=0; i<n; i++){
            arr[i] = scan.nextInt();
        }
        int sum=0;
        for(int i=0; i<n; i++){
            sum += arr[i];
        }
        System.out.println(sum);
    }
}
