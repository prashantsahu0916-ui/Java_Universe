package Array_01;

import java.util.Scanner;

public class JaggedArray04 {
    public static void main(String[] args){
        // initialize jagged arry
        int [][]arr = new int[3][];
        arr[0]=new int[3];
        arr[1]=new int[2];
        arr[2]=new int[1];
        // length of whole array it means how many referances contain other arrys
        System.out.println(arr.length);
        // length of each others arrays by it's referances
        System.out.println(arr[0].length);
        System.out.println(arr[1].length);
        System.out.println(arr[2].length);
        // taking input in each array according to it's size
        Scanner sc = new Scanner(System.in);
        int sum =0;
        int count =0;

        for(int i=0; i<arr.length; i++){
            System.out.println("Enter the number :"  +(i+1)+ " array");
            for(int j=0; j<arr[i].length; j++){
                arr[i][j]=sc.nextInt();
                sum+=arr[i][j];

            }
            count = count+arr[i].length;

        }
        System.out.println("sum is :" +sum);
        System.out.println("Total element is :" +count);
        System.out.println("Avg is :" +(double)sum/count);

    }
}
