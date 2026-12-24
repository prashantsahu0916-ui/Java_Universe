package Array2D;

// Mentor analysis: For-each loop se 2D array ki har row aur har element print kiya gaya hai.

public class For_EachLoop04 {
    public static void main(String[] args) {
        int arr[][] = {{1,2,3} , {1,2,4},{5,3,7},{1,2,3}};
        //1st method
//

        // Har baar a me ek poori row (int array) aati hai.
        for(int[] a : arr){
            // Inner loop us row ke elements print karta hai.
            for(int ele: a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. 2D array me outer for-each row deta hai, isliye variable type int[] hai.
 * 2. For-each me index nahi milta; index chahiye to normal loop use karo.
 * 3. Jagged array par bhi ye aaram se chalta hai kyunki har row apni length rakhti hai.
 * 4. Time Complexity: O(rows x columns). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does for-each work on a 2D array?
 * Ans. The outer loop gives each row as an int array, and the inner loop gives each element of that row.
 *
 * Q2. When is for-each not suitable?
 * Ans. When we need indexes or want to modify elements by position.
 *
 * Q3. Does it work for jagged arrays?
 * Ans. Yes, because each row is traversed according to its own length.
 *
 * Q4. What is the complexity?
 * Ans. Time is O(total elements) and extra space is O(1).
 */
