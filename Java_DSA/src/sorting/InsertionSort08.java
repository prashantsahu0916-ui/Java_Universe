package sorting;

// Mentor analysis: Ye Insertion Sort hai: har element ko uske left wale sorted hisse me sahi jagah tak peeche swap karke insert karta hai.

public class InsertionSort08 {
    public static void main(String[] args) {
        int[] arr = {1,2,4,3,6,7,9,};
        // Index 1 se shuru karo; pehla element akela sorted mana jata hai.
        for(int i =1; i<arr.length; i++){
            int j = i;
            // Jab tak current element left wale se chhota hai, peeche bhejo.
            while(j>0 && arr[j]<arr[j-1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
        }
        // Sorted array print karo.
        for(int ele: arr) System.out.print(ele+" ");
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Insertion Sort array ko sorted aur unsorted hisso me baant kar sochta hai; left hissa hamesha sorted rehta hai.
 * 2. Ye version shifting ki jagah adjacent swaps use karta hai, result same hai.
 * 3. Best case already sorted array me O(n), average/worst case O(n^2); extra space O(1).
 * 4. Equal elements swap nahi hote kyunki condition arr[j] < arr[j-1] hai, isliye ye stable hai.
 * 5. Chhote ya nearly sorted data par Insertion Sort bahut achha perform karta hai; isiliye kai library sorts chhote hisso par ise use karte hain.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does Insertion Sort work?
 * Ans. Insertion Sort takes one element at a time and inserts it into its correct position in the already sorted left part of the array.
 *
 * Q2. What is the best-case complexity of Insertion Sort?
 * Ans. The best case is O(n) when the array is already sorted.
 *
 * Q3. What are the worst-case time and space complexities?
 * Ans. The worst-case time complexity is O(n squared), and the space complexity is O(1).
 *
 * Q4. Is Insertion Sort stable and in-place?
 * Ans. Yes, this implementation is both stable and in-place.
 *
 * Q5. When is Insertion Sort a good choice?
 * Ans. It is a good choice for small or nearly sorted arrays because it is simple and adaptive.
 *
 */
