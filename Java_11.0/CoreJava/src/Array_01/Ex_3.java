package Array_01;

import java.util.Scanner;

public class Ex_3 {
    public static void main(String[] args) {
        int [][] arr= new int[3][4];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<4;j++)
            {
                System.out.println("ENTER NUMBER in Row and coloum = "+i+" and "+j);
                arr[i][j]=sc.nextInt();
            }
        }

        //INITIALIZATION OF ARRAY
        int [][] x = { {1,2,3,4}, {1,0,5,4}, {1,2,4,4}};
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<4;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    }
}
