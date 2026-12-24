package Array_01;

// Mentor analysis (Hinglish): Yeh jagged array hai - har row ki length alag hai (3,2,1).
// Nested loop se input, total sum, count aur average nikalta hai.

import java.util.Scanner;

public class JaggedArray04 {
    public static void main(String[] args){
        // initialize jagged arry
        // Mentor: pehle sirf 3 row references bane, inner arrays baad me bane
        int [][]arr = new int[3][];
        arr[0]=new int[3];
        arr[1]=new int[2];
        arr[2]=new int[1];
        // length of whole array it means how many referances contain other arrys
        System.out.println(arr.length);
        // length of each others arrays by it's referances
        System.out.println(arr[0].length);
        System.out.println(arr[1].length);
        System.out.println(arr[2].length);
        // taking input in each array according to it's size
        Scanner sc = new Scanner(System.in);
        int sum =0;
        int count =0;

        // Mentor: outer loop row, inner loop us row ke elements ke liye
        for(int i=0; i<arr.length; i++){
            System.out.println("Enter the number :"  +(i+1)+ " array");
            for(int j=0; j<arr[i].length; j++){
                arr[i][j]=sc.nextInt();
                sum+=arr[i][j];

            }
            count = count+arr[i].length;

        }
        System.out.println("sum is :" +sum);
        System.out.println("Total element is :" +count);
        // Mentor: (double) cast se decimal average milega, integer division nahi
        System.out.println("Avg is :" +(double)sum/count);

    }
}

/*
IMPORTANT CONCEPTS:
- Jagged array = array of arrays jisme har inner array ki length alag ho sakti hai; Java me 2D array asal me references ka array hai.
- arr.length = rows (3), arr[i].length = us row ke columns. Inner array allocate na karo to arr[i] null rahega aur NullPointerException aayega.
- Time complexity O(total elements) = O(6) yahan; space bhi total elements ke barabar. Nested loop bound hamesha arr[i].length rakho, fixed number nahi.
- Edge case: count 0 ho to (double)sum/count Infinity/NaN dega, exception nahi (floating division). Scanner close nahi kiya gaya - chhote program me theek, bade me try-with-resources use karo.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is a jagged array in Java?
A1. A jagged array is an array of arrays where each inner array can have a different length, unlike a rectangular 2D array.
Q2. Why is arr.length different from arr[0].length?
A2. arr.length gives the number of row references, while arr[0].length gives the number of elements in the first row.
Q3. What happens if an inner array is not initialized?
A3. That row reference stays null, and accessing arr[i].length or arr[i][j] throws NullPointerException.
Q4. Why cast sum to double while computing average?
A4. To force floating-point division; otherwise integer division would truncate the decimal part.
Q5. What is the time complexity of traversing a jagged array?
A5. O(n) where n is the total number of elements across all rows.
*/
