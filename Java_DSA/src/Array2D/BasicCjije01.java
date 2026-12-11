package Array2D;

import java.util.Scanner;

public class BasicCjije01 {
    public static void main(String[] args) {
        int[][] arr = new int[3][4]; //{{0,0,0,0}, {0,0,0,0} , {0,0,0,0}}
        System.out.println(arr.length+" "+arr[0].length); //index


        //input
        System.out.println("Enter the element of array ");
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }

        }




        //output
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
       int [][] anotherway= {{10,0,4,9}, {0,0,0,0} , {0,0,0,0}};
        for (int i = 0; i < anotherway.length; i++) {
            for (int j = 0; j < anotherway[i].length; j++) {
                System.out.print(anotherway[i][j]+" ");
            }
            System.out.println();
        }
    }
}
