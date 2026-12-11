package Array2D;

import java.util.Scanner;

public class FindTheRowWithMaximumSum02 {
    public static void main(String[] args) {
        int[][] arr = new int[3][4];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements of array ");
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        int maxSum =0;
        int row = -1;

        for(int i=0;i<3;i++){
            int sum = 0;
            for(int j=0;j<4;j++){
                 sum+=arr[i][j];
                }
            if(maxSum<sum){
                maxSum=sum;
                row = i;
            }
        }
        System.out.println(maxSum+" "+row);
    }
}
