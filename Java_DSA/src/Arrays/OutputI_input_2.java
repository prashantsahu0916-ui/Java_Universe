package Arrays;

// Mentor analysis: Pehle ready-made array print kiya gaya hai, phir user se 7 numbers lekar print kiye gaye hain.

import java.util.Scanner;

public class OutputI_input_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int [] arr = {1, 2 , 3, 4, 5,};
        // length se total elements milte hain, index 0 se n-1 tak.
        int n = arr.length;  //index - 0 to n-1
        //output
        for(int i=0; i<n; i++){
            System.out.println(arr[i]+" ");
        }

        //input
        // Naya int array default 0 values se bhara hota hai.
        int[] karan = new int[7];
        //by default value array me 0 store hota hai array khali nai rahta

        for(int i=0; i<7; i++){
            System.out.println("Enter number: ");
            karan[i] = input.nextInt();
        }
        for(int i=0; i<7; i++){
            System.out.println(karan[i]+" ");
        }

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Array literal {1,2,3,4,5} se values seedha di ja sakti hain.
 * 2. new int[7] khaali nahi hota; har jagah default 0 hota hai.
 * 3. Input aur output dono ke liye loop traversal use hua hai.
 * 4. Time Complexity: O(n). Space Complexity: O(n).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the default value in a new int array?
 * Ans. Every element is initialized to zero.
 *
 * Q2. What does arr.length give?
 * Ans. It gives the total number of elements in the array.
 *
 * Q3. What are valid indexes for length n?
 * Ans. Valid indexes are from 0 to n minus 1.
 *
 * Q4. What is traversal?
 * Ans. Traversal means visiting every element of the array, usually with a loop.
 */
