package Arrays;

// Mentor analysis: Arrays.sort se array ko ascending order me sort karke pehle aur baad me print kiya gaya hai.
import java.util.Arrays;
public class SortArrayBuidIn9 {
    public static void main(String[] args){
        //sort -- ascending order
        int[] arr = {4,1,7,-3,0,1,100,-2};
        print(arr);
        // Built-in sort original array ko hi badal deta hai.
        Arrays.sort(arr);
        print(arr);
    }
    public static void print(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Arrays.sort primitive array ko ascending order me in-place sort karta hai.
 * 2. Original order kho jata hai; agar chahiye to pehle copy banao.
 * 3. Descending ke liye primitive array par seedha reverse order nahi milta, Integer[] ya manual reverse lagta hai.
 * 4. Time Complexity: O(n log n) average. Extra Space: implementation par nirbhar, aam taur par kam.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you sort an array in Java?
 * Ans. I can use Arrays.sort(arr), which sorts the array in ascending order in place.
 *
 * Q2. Does Arrays.sort create a new array?
 * Ans. No, it modifies the original array.
 *
 * Q3. What is the time complexity of Arrays.sort for primitives?
 * Ans. It is O(n log n) on average using a tuned quicksort variant.
 *
 * Q4. How would you sort in descending order?
 * Ans. I can sort ascending and reverse, or use Integer array with a comparator.
 */
