package Array_01;

// Mentor analysis (Hinglish): Salesmen ke liye jagged array - har salesman ki sales entries alag count ki ho sakti hain.
// Runtime par n aur har row ki size user se li gayi hai.

import java.util.Scanner;

public class JaggedAssignment05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number of How many Salesmen ?");
        int n = sc.nextInt();
        // Mentor: n rows fix, har row ki length baad me user decide karega
        int[][] arr = new int[n][];
        for(int i=0; i<n; i++){
            int sum = 0;
            int count = 0;
            System.out.println("Enter the sales by salesman "+ (i+1));
            //int m = sc.nextInt();
            // Mentor: size seedha input se - negative size par NegativeArraySizeException
            arr[i]=new int[sc.nextInt()];  // arr[i] = new int[m] but this is not optimize
            System.out.println("Enter the values of sales for salesman  "+ (i+1));
            for(int j=0; j<arr[i].length; j++){

                arr[i][j]=sc.nextInt();
                sum+=arr[i][j];

            }
            count= count + arr[i].length;
            // Mentor: BUG yahan hai - average ki jagah sirf sum print ho raha hai (notes dekho)
            System.out.println("Avegerage of value of sales by salesman "+(i+1)+" Is: " + (double)sum);


        }
    }
}

/*
IMPORTANT CONCEPTS:
- Real-life jagged use-case: har salesman ki sales count alag, isliye rectangular array wasteful hota.
- BUG (logic fix nahi kiya): last line me (double)sum print hai, average nahi. Sahi hota (double)sum/count ya sum/arr[i].length. count variable calculate hota hai par use nahi hota.
- Edge cases: salesman ki sales count 0 ho to average division-by-zero (double me NaN); negative n/size par NegativeArraySizeException; non-numeric input par InputMismatchException - koi handling nahi hai.
- Complexity O(total sales entries) time, utni hi space. sum/count har salesman ke liye loop ke andar reset hote hain - sahi jagah hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Why use a jagged array for salesmen data?
A1. Because each salesman may have a different number of sales entries, so rows of different lengths avoid wasted space.
Q2. What is the bug in the average calculation here?
A2. It prints only the sum cast to double instead of dividing sum by count, so the printed average is wrong.
Q3. What exception occurs for a negative array size?
A3. NegativeArraySizeException at runtime when the array is created.
Q4. Where should sum be declared in such per-row calculations?
A4. Inside the outer loop, so it resets for every row or salesman.
Q5. How would you make this program robust?
A5. Validate inputs, handle InputMismatchException, and guard against zero entries before dividing.
*/
