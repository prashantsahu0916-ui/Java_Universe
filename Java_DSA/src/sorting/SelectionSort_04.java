package sorting;

import java.util.Scanner;

public class SelectionSort_04 {
    public static void printarr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5, 2, 7, 6, 0, 7, 1, 2, 4};
        int n = arr.length;
        printarr(arr);
        for(int i=0;i<n;i++){
            int min = Integer.MAX_VALUE;
            int mindex=-1;
            for(int j=i;j<n;j++){
                if(arr[j]<min){
                    min=arr[j];
                    mindex=j;
                }
            }
            int temp = arr[i];
            arr[i]= arr[mindex];
            arr[mindex]=temp;
        }
        printarr(arr);
    }
}
