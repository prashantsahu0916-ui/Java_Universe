package Array_01;

import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        int [] arr = new int [5];
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter number ");
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
            sum = sum +arr[i];

        }
        System.out.println("the sum is "+sum);
        System.out.println("avg is " + (double)sum/arr.length);


    }
}
