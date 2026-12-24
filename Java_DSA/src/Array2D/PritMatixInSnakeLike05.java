package Array2D;

// Mentor analysis: Matrix ko snake pattern me print kiya gaya hai — even row left-to-right, odd row right-to-left.

public class PritMatixInSnakeLike05 {
    public static void main(String[] args) {
        int arr[][] = {{1, 2, 3}, {1, 2, 4}, {5, 3, 7}, {1, 2, 3}};
       for(int i=0;i<arr.length;i++){
           // Even row seedha print hogi.
           if(i%2==0) {
               for (int j = 0; j < arr[0].length; j++) {
                   System.out.print(arr[i][j]+" ");
               }
           }
           else{
               // Odd row ulta print hogi, yahi snake pattern hai.
               for (int j = arr[0].length-1; j >=0; j--) {
                   System.out.print(arr[i][j]+" ");
               }
           }
           System.out.println();

       }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Snake traversal me direction har row ke baad badal jati hai.
 * 2. i % 2 == 0 se pata chalta hai row even hai ya odd.
 * 3. Ye code rectangular matrix maan kar chalta hai; jagged rows par arr[i].length use karna chahiye.
 * 4. Time Complexity: O(rows x columns). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is snake pattern traversal?
 * Ans. Even rows are printed left to right and odd rows right to left, like a snake moving through the matrix.
 *
 * Q2. How do you detect the direction?
 * Ans. By checking whether the row index is even or odd using modulo two.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(rows multiplied by columns).
 *
 * Q4. How much extra space is used?
 * Ans. Only O(1) extra space is used.
 */
