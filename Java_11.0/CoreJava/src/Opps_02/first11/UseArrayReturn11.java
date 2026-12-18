package Opps_02.first11;

import java.util.Scanner;

public class UseArrayReturn11 {
    public static void main(String[] args) {
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter number:");
            arr[i] = sc.nextInt();
        }
        ArrayReturn11 obj = new ArrayReturn11();
        double[] ans = obj.calculator(arr);
        System.out.println("The sum is:"+ans[0]);
        System.out.println("The average is:"+ans[1]);
    }

}
