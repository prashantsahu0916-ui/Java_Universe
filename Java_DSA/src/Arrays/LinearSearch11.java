package Arrays;

import java.util.Scanner;

public class LinearSearch11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter arr size:");
        int x = sc.nextInt();
        int[] arr = new int[x];
        System.out.println("Enter arr elements:");
        for (int i = 0; i < x; i++) {
            arr[i] = sc.nextInt();
        }
            System.out.println("Enter the serching Element:");
            int target = sc.nextInt();

            boolean flag = false;

            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == target) flag = true;
                break;
            }

            if (flag == false) System.out.println("Not Found");
            else System.out.println("Found");
        }
    }
