package Arrays;

// Mentor analysis: Do sorted arrays ko two pointers se ek bade sorted array me merge kiya gaya hai.

public class Merge2SortedArrays21 {
    //Merge 2 Sorted Arrays in a single big array.
    public static void main(String[] args) {
        int[] a = {2,3,6,8,9};
        int[] b = {1,2,3,4,5,7};
        // Result array ka size dono ke size ka sum hai.
        int[] c = new int[a.length+b.length];
        for(int ele: c) System.out.print(ele+" ");
        System.out.println();
        merge(a,b,c);
        for(int ele: c) System.out.print(ele+" ");
        System.out.println();


    }
    public static void merge(int[] a,int[] b,int[] c){
        int i=0, j=0, k=0;
        // Dono arrays me elements bache hain tab tak compare karo.
        while(i<a.length && j<b.length){
            if(a[i]<=b[j]){
                c[k]=a[i];
                i++; k++; // also we can return as c[k++] = a[i++];
            }
            else if(a[i]>=b[j]){
                c[k]=b[j];
                j++; k++;
            }
        }
        // Ek array khatam ho jaye to dusre ke bache elements copy karo.
        while(i<a.length){
            c[k++]=a[i++];
        }
        while(j<b.length){
            c[k++]=b[j++];
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Merge tabhi sorted result deta hai jab dono input arrays pehle se sorted hon.
 * 2. i, j aur k teen pointers hain: a ke liye, b ke liye aur result c ke liye.
 * 3. a[i] <= b[j] lene se equal elements me a wala pehle aata hai, ye stable merge ki taraf ek kadam hai.
 * 4. Time Complexity: O(n + m). Space Complexity: O(n + m) result array ke liye.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you merge two sorted arrays?
 * Ans. I use two pointers, repeatedly pick the smaller current element, and then copy the remaining elements.
 *
 * Q2. Why must the input arrays be sorted?
 * Ans. The merge logic assumes the smallest remaining element is at the front of each array.
 *
 * Q3. What is the time complexity of merging?
 * Ans. It is O(n + m) because every element is processed once.
 *
 * Q4. How much extra space is needed?
 * Ans. O(n + m) space is needed for the merged array.
 */
