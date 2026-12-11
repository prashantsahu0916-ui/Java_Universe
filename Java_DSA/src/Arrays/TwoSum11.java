package Arrays;

import java.util.Scanner;

public class TwoSum11 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Two Sum");
        System.out.println("Enter The Target Number: ");
        int target = scan.nextInt();
        System.out.println("Enter The Array Size: ");
        int n = scan.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter Array Elements : ");
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }
        System.out.println(twoSum(arr, target));
    }
public static boolean twoSum(int[] arr, int target){
        for (int i = 0; i<arr.length; i++){
            for (int j = i+1; j<arr.length; j++){
                if (arr[i]+arr[j]==target) return true;
            }
        }
        return false;
}
}
