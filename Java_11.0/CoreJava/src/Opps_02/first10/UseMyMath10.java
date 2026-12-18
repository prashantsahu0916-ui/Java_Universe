package Opps_02.first10;

import Opps_02.first09.MyMath09;

import java.util.Scanner;

public class UseMyMath10 {
    public static void main(String[] args) {
        int []arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i =0; i<arr.length;i++){
            System.out.println("Enter number:");
            arr[i] = sc.nextInt();
        }
        MyMath09 obj = new MyMath09();
        int ans;
        ans = obj.sum(arr);
        System.out.println("The sum is: " + ans);
    }
}
