package sorting;

import java.util.Scanner;

public class Bubble_Sort_02 {
    public static void printarr(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr= {5,2,7,6,0,7,1,2,4};
        int n = arr.length;
        printarr(arr);
//        for(int i=0;i<n-1;i++) {
//            for (int j = 0; j < n - 1-i; j++) {  //-i bcz last element is always sort in each passes
//                if (arr[j] > arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                }
//            }
        //more optimize
        for(int i=0;i<n-1;i++) {
            boolean Is_sorted = true;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    Is_sorted = false;
                }

            }
            if(Is_sorted==true) break;
        }
       printarr(arr);

    }
}
