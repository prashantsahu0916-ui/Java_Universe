package Opps_02.first11;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye Scanner se 5 numbers lekar ArrayReturn11.calculator() se sum aur average print karta hai.
 */

import java.util.Scanner;

public class UseArrayReturn11 {
    public static void main(String[] args) {
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter number:");
            arr[i] = sc.nextInt();
        }
        ArrayReturn11 obj = new ArrayReturn11();
        double[] ans = obj.calculator(arr); // ans[0]=sum, ans[1]=average
        System.out.println("The sum is:"+ans[0]); // sum double me print hoga, jaise 15.0
        System.out.println("The average is:"+ans[1]);
    }

}

/*
IMPORTANT CONCEPTS:
- Sum double array me hai isliye 15 ki jagah 15.0 print hoga - ye chhota sa output quirk hai.
- ans[0], ans[1] ka matlab yaad rakhna padta hai; galat index par ArrayIndexOutOfBoundsException aayega.
- Scanner close nahi kiya; invalid input par InputMismatchException.
- Complexity O(n).

INTERVIEW QUESTIONS AND ANSWERS:
Q1. Why does the sum print as 15.0 instead of 15?
A1. Because it is stored in a double array, so it prints with a decimal point.
Q2. What do ans[0] and ans[1] hold?
A2. ans[0] holds the sum and ans[1] holds the average, as decided inside calculator.
Q3. What exception occurs for a wrong index?
A3. ArrayIndexOutOfBoundsException is thrown at runtime.
Q4. How could this design be improved?
A4. By returning an object with clearly named fields instead of relying on array positions.
*/
