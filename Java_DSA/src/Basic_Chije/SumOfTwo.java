package Basic_Chije;

/*
 * MENTOR ANALYSIS (Hinglish):
 * Scanner se do int input leke unka sum print karna hai.
 * Flow simple hai: prompt dikhao, number padho, prompt dikhao, number padho,
 * jodo, result print karo. Dhyan do — bade numbers par int overflow ho sakta hai.
 */

import java.util.Scanner; // input ke liye Scanner import kiya

public class SumOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // keyboard se input padhne wala object
        System.out.println("Enter the first number"); // user ko prompt dikhaya
        int a = sc.nextInt(); // pehla integer padha; decimal/text diya to exception aayega
        System.out.println("Enter the second number");
        int b = sc.nextInt(); // doosra integer padha
        int c = a + b; // sum calculate karke c me store kiya
        System.out.println("The sum is ");
        System.out.println(c); // sum alag line par print hoga
}
}

/*
 * ================= IMPORTANT CONCEPTS =================
 * 1. Scanner.nextInt() sirf integer padhta hai. Decimal (2.5) ya text (abc)
 *    input doge to InputMismatchException aayega aur program ruk jayega.
 * 2. int overflow: int ki range lagbhag -2.1 arab se +2.1 arab tak hai.
 *    2000000000 + 2000000000 doge to answer negative aayega (wrap around),
 *    error nahi. Bade sum ke liye long use karo — DSA me ye common bug hai.
 * 3. Prompt pehle, input baad me: user ko pata hona chahiye ki kya type karna
 *    hai, isliye har nextInt() se pehle message print kiya gaya hai.
 * 4. Variable c alag se banaya hai taaki sum store ho; seedha
 *    System.out.println(a + b) bhi likh sakte the. Alag variable rakhna
 *    debugging aur aage use karne ke liye achha hota hai.
 * 5. Scanner close nahi kiya gaya — chhote program me chal jata hai, lekin
 *    achhi practice sc.close() hai (System.in band hone ka dhyan rakh ke).
 * 6. Complexity: O(1) time, O(1) space.
 *
 * ================= INTERVIEW QUESTIONS AND ANSWERS =================
 * Q1. How does Scanner read integer input?
 * A1. We create a Scanner object with System.in and call nextInt(), which waits
 *     for the user to type an integer and returns it as an int value.
 *
 * Q2. What happens if the user enters 2.5 when nextInt() is expected?
 * A2. It throws an InputMismatchException because 2.5 is not a valid integer,
 *     and the program terminates unless the exception is handled.
 *
 * Q3. What is the range of int in Java, and what happens beyond it?
 * A3. Int is 32-bit, ranging from -2147483648 to 2147483647. Beyond that,
 *     addition overflows and wraps around to negative values without any error.
 *
 * Q4. How would you make this program handle very large numbers?
 * A4. Use long instead of int, with nextLong() for input. Long is 64-bit and
 *     can hold much larger values before overflowing.
 *
 * Q5. Why do we print a prompt before reading input?
 * A5. So the user knows what the program is waiting for. Without a prompt, the
 *     screen would just appear blank and the user would not know to type.
 */
