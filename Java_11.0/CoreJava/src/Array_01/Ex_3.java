package Array_01;

import java.util.Scanner;

// Mentor notes: Ye program 3 rows aur 4 columns wala 2D array banata hai,
// user se har cell me number leta hai, phir matrix form me print karta hai.
public class Ex_3 {
    public static void main(String[] args) {
        // 2D array banaya: 3 rows, har row me 4 columns.
        int [][] arr= new int[3][4];

        // Keyboard se input lene ke liye Scanner banaya.
        Scanner sc=new Scanner(System.in);

        // Outer loop rows ke liye hai: i = 0, 1, 2.
        for(int i=0;i<3;i++)
        {
            // Inner loop columns ke liye hai: j = 0, 1, 2, 3.
            for(int j=0;j<4;j++)
            {
                System.out.println("ENTER NUMBER in Row and coloum = "+i+" and "+j);

                // Number ko row i aur column j wale cell me store kiya.
                arr[i][j]=sc.nextInt();
            }
        }

        //INITIALIZATION OF ARRAY
        // Ye dusra 2D array direct values ke saath initialize kiya gaya hai.
        // Note: Is program me x print nahi ho raha, print arr ho raha hai.
        int [][] x = { {1,2,3,4}, {1,0,5,4}, {1,2,4,4}};

        // Matrix ko row by row print karne ke liye nested loop.
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<4;j++)
            {
                // print use kiya hai taaki ek row ke numbers ek hi line me aayein.
                System.out.print(arr[i][j]+" ");
            }

            // Ek row complete hone ke baad next line par jao.
            System.out.println();
        }

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. 2D array ko array of arrays kaha jata hai. Java me int[][] ka matlab hai
 *    ek array jiske har element ke andar ek aur int array hai.
 * 2. new int[3][4] ka matlab hai 3 rows aur har row me 4 columns.
 *    Total elements = 3 x 4 = 12.
 * 3. arr[i][j] me i row index hai aur j column index hai.
 * 4. 2D array ko traverse karne ke liye nested loop use hota hai:
 *    outer loop rows ke liye, inner loop columns ke liye.
 * 5. arr.length rows ki sankhya deta hai. arr[i].length us row ke columns
 *    ki sankhya deta hai.
 * 6. Direct initialization me values curly braces me di jati hain, jaise
 *    int[][] x = {{1,2}, {3,4}};
 * 7. Is code me x initialize hua hai lekin use nahi hua. Print arr ho raha hai,
 *    isliye output user ke diye gaye numbers ka hoga, x ki values ka nahi.
 * 8. Time Complexity: O(rows x columns), kyunki har cell ek baar visit hota hai.
 *    Space Complexity: O(rows x columns), kyunki utne elements store hote hain.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is a two-dimensional array in Java?
 * Ans. A two-dimensional array is an array of arrays, commonly used to store
 *      data in rows and columns like a matrix.
 *
 * Q2. How do you declare and create a 2D array in Java?
 * Ans. We can write int[][] arr = new int[3][4]; where 3 is the number of
 *      rows and 4 is the number of columns in each row.
 *
 * Q3. How do you find the number of rows and columns in a 2D array?
 * Ans. arr.length gives the number of rows, and arr[i].length gives the
 *      number of columns in a particular row.
 *
 * Q4. Why do we use nested loops for a 2D array?
 * Ans. We use nested loops because the outer loop traverses the rows and the
 *      inner loop traverses the columns of each row.
 *
 * Q5. What is the default value of elements in an int 2D array?
 * Ans. The default value of every element in an int 2D array is zero.
 *
 * Q6. What is the time complexity of traversing a matrix?
 * Ans. The time complexity is O(rows multiplied by columns) because every
 *      element of the matrix is visited once.
 */
