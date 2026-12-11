package Arrays;

import java.util.Scanner;

public class RotateRight {
        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
            int n  = arr.length;
            //Rotate the array to left clock wise direction by d(intput from user) steps
            System.out.println("Enter the number of Stpes:");
            Scanner sc = new Scanner(System.in);
            int d = sc.nextInt();
            d=d%n;  //for only d>n bcz for when d is less than n , d value is a same

            rotate(arr,0,n-1);
            rotate(arr,0,d-1);
            rotate(arr,d,n-1);
            for(int ele : arr)System.out.print(ele+" ");

        }
        public static void rotate(int arr[], int i, int j){
            while(i<j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }
    }

