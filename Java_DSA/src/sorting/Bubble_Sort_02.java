package sorting;

// Mentor analysis: Ye optimized Bubble Sort hai: har pass me bade element ko right side bubble ki tarah bhejta hai, aur agar ek pass me koi swap na ho to early break kar deta hai.

import java.util.Scanner;

public class Bubble_Sort_02 {
    // Array ko ek line me print karne wala helper method.
    public static void printarr(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr= {5,2,7,6,0,7,1,2,4};
        int n = arr.length;
        // Sorting se pehle original array print kiya.
        printarr(arr);
//        for(int i=0;i<n-1;i++) {
//            for (int j = 0; j < n - 1-i; j++) {  //-i bcz last element is always sort in each passes
//                if (arr[j] > arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                }
//            }
        //more optimize
        for(int i=0;i<n-1;i++) {
            // Maan lo array sorted hai; swap hua to ye false ho jayega.
            boolean Is_sorted = true;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    Is_sorted = false;
                }

            }
            // Koi swap nahi hua matlab array sorted hai, ruk jao.
            if(Is_sorted==true) break;
        }
       printarr(arr);

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Bubble Sort adjacent elements compare karke galat order wale pair ko swap karta hai.
 * 2. Har pass ke baad sabse bada unsorted element apni sahi jagah, yani end me, pahunch jata hai; isliye inner loop me n-1-i tak hi jana padta hai.
 * 3. Is_sorted flag optimization hai: already sorted array me sirf ek pass lagega.
 * 4. Best case O(n), average/worst case O(n^2); extra space O(1) hai kyunki sorting in-place hai.
 * 5. Sirf arr[j] > arr[j+1] par swap hota hai, equal elements ka order nahi badalta, isliye Bubble Sort stable hai.
 * 6. Scanner import/object use nahi hua hai; array hardcoded hai. Ye logic bug nahi, bas unused code hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does Bubble Sort work?
 * Ans. Bubble Sort repeatedly compares adjacent elements and swaps them if they are in the wrong order, so the largest element moves to the end after each pass.
 *
 * Q2. What is the best-case time complexity of optimized Bubble Sort?
 * Ans. The best case is O(n) when the array is already sorted and we use a flag to stop after one pass with no swaps.
 *
 * Q3. What are the worst-case time and space complexities?
 * Ans. The worst-case time complexity is O(n squared), and the space complexity is O(1) because sorting is done in place.
 *
 * Q4. Is Bubble Sort stable?
 * Ans. Yes, Bubble Sort is stable if we swap only when the left element is strictly greater than the right element.
 *
 * Q5. Why does the inner loop run only till n-1-i?
 * Ans. After i passes, the last i elements are already in their correct positions, so we do not need to compare them again.
 *
 */
