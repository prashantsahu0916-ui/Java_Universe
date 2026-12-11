package Arrays;

import java.util.Scanner;

public class Maximum_05 {
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int n = scan.nextInt();
         int [] arr = new int[n];
         System.out.print("Enter the elements of the array : ");
         for(int i=0; i<n; i++){
             arr[i] = scan.nextInt();
         }
         int max  = Integer.MIN_VALUE;
         for(int i=0; i<n; i++){
             if(arr[i]>max) max = arr[i];
         }
         System.out.println(max);
    }
}
