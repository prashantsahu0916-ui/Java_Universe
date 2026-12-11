package Array_01;

import java.util.Scanner;

public class JaggedAssignment05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number of How many Salesmen ?");
        int n = sc.nextInt();
        int[][] arr = new int[n][];
        for(int i=0; i<n; i++){
            int sum = 0;
            int count = 0;
            System.out.println("Enter the sales by salesman "+ (i+1));
            //int m = sc.nextInt();
            arr[i]=new int[sc.nextInt()];  // arr[i] = new int[m] but this is not optimize
            System.out.println("Enter the values of sales for salesman  "+ (i+1));
            for(int j=0; j<arr[i].length; j++){

                arr[i][j]=sc.nextInt();
                sum+=arr[i][j];

            }
            count= count + arr[i].length;
            System.out.println("Avegerage of value of sales by salesman "+(i+1)+" Is: " + (double)sum);


        }
    }
}
