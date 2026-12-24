package Array2D;

// Mentor analysis: 3x4 matrix me user se input lekar row-wise print kiya gaya hai, phir direct initialization bhi dikhaya hai.

import java.util.Scanner;

public class BasicCjije01 {
    public static void main(String[] args) {
        int[][] arr = new int[3][4]; //{{0,0,0,0}, {0,0,0,0} , {0,0,0,0}}
        // arr.length = rows, arr[0].length = pehli row ke columns.
        System.out.println(arr.length+" "+arr[0].length); //index


        //input
        System.out.println("Enter the element of array ");
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                // Row i, column j par value store ho rahi hai.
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

/*
 * IMPORTANT CONCEPTS
 * 1. 2D array array of arrays hai; arr[i] ek poori row hai.
 * 2. Nested loop me outer rows aur inner columns ke liye chalta hai.
 * 3. new int[3][4] ke sab elements default 0 hote hain.
 * 4. Time Complexity: O(rows x columns). Space Complexity: O(rows x columns).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is a 2D array in Java?
 * Ans. It is an array of arrays, used to represent rows and columns.
 *
 * Q2. How do you get rows and columns?
 * Ans. arr.length gives rows and arr[0].length gives columns in the first row.
 *
 * Q3. What is the default value in an int matrix?
 * Ans. Every element is initialized to zero.
 *
 * Q4. What is traversal complexity?
 * Ans. It is O(rows multiplied by columns).
 */
