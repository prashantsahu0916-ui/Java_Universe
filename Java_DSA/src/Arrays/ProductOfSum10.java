package Arrays;

import java.util.Scanner;

public class ProductOfSum10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //min of array
        int[] arr = {1, 2,4, 5, 6};
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min) min=arr[i];
        }
        System.out.print(min+" ");

    }
}
