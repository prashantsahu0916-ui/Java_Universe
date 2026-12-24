package sorting;

// Mentor analysis: Ye Selection Sort hai: har round me unsorted hisse ka sabse chhota element dhundh kar use current position par swap kar deta hai.

import java.util.Scanner;

public class SelectionSort_04 {
    // Array print karne wala helper method.
    public static void printarr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5, 2, 7, 6, 0, 7, 1, 2, 4};
        int n = arr.length;
        printarr(arr);
        for(int i=0;i<n;i++){
            // Minimum ki shuruaat sabse badi value se karo.
            int min = Integer.MAX_VALUE;
            // Minimum element ka index yahan store hoga.
            int mindex=-1;
            for(int j=i;j<n;j++){
                if(arr[j]<min){
                    min=arr[j];
                    mindex=j;
                }
            }
            // Minimum ko position i par lane ke liye swap karo.
            int temp = arr[i];
            arr[i]= arr[mindex];
            arr[mindex]=temp;
        }
        printarr(arr);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Selection Sort har pass me minimum element select karke sorted hisse ke end me rakh deta hai.
 * 2. Comparisons hamesha lagbhag n*(n-1)/2 hote hain, isliye best, average aur worst teeno case me time O(n^2) hai; array pehle se sorted ho tab bhi fayda nahi milta.
 * 3. Swaps zyada se zyada n-1 hote hain, ye iski khaasiyat hai jab write/swap costly ho.
 * 4. Extra space O(1) hai, lekin Selection Sort generally stable nahi hota kyunki door ka element swap hokar equal elements ka order badal sakta hai.
 * 5. Scanner import/object use nahi hua; mindex -1 se shuru hai lekin n>0 par inner loop hamesha use set kar dega. Last pass me element khud se hi swap hota hai, harmless hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does Selection Sort work?
 * Ans. Selection Sort repeatedly finds the minimum element from the unsorted part and swaps it into its correct position.
 *
 * Q2. What is the time complexity of Selection Sort?
 * Ans. It is O(n squared) in the best, average and worst cases because it always scans the unsorted part.
 *
 * Q3. How many swaps does Selection Sort make?
 * Ans. It makes at most n minus one swaps, which is useful when swaps are costly.
 *
 * Q4. Is Selection Sort stable?
 * Ans. No, Selection Sort is generally not stable because swapping can change the relative order of equal elements.
 *
 * Q5. What is its space complexity?
 * Ans. The space complexity is O(1) because it sorts in place.
 *
 */
