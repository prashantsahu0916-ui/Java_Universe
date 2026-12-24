package Array2D;

// Mentor analysis: Matrix ko column-wise print kiya gaya hai — pehle poora pehla column, phir dusra, aise hi aage.

public class ColumWisePrint03 {

    public static void main(String []args){
        int arr[][] = {{1,2,3} , {1,2,4},{5,3,7},{1,2,3}};
// Inner loop us column ki saari rows print karta hai.
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr[i].length;j++){    this will not run because index bound error will comes
//                    reson second loops run more time analyis by dry run
//                System.out.print(arr[j][i]+" ");
//            }
//        }
           // Outer loop column fix karta hai.
           for(int j=0;j<arr[0].length;j++){
               for(int i=0;i<arr.length;i++){
                  System.out.print(arr[i][j]+" ");
              }
               System.out.println();
          }
    }

}

/*
 * IMPORTANT CONCEPTS
 * 1. Column-wise traversal me loop ka order ulta hota hai: pehle column, phir row.
 * 2. Ye code rectangular matrix maan kar chalta hai; jagged array me arr[0].length sab rows par lagu nahi hoga.
 * 3. Khaali array par arr[0] exception dega.
 * 4. Time Complexity: O(rows x columns). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you print a matrix column-wise?
 * Ans. I fix the column in the outer loop and iterate over all rows in the inner loop.
 *
 * Q2. How is it different from row-wise printing?
 * Ans. Only the order of the two loops is exchanged.
 *
 * Q3. What assumption does this code make?
 * Ans. It assumes all rows have the same number of columns.
 *
 * Q4. What is the complexity?
 * Ans. Time is O(rows multiplied by columns) and extra space is O(1).
 */
