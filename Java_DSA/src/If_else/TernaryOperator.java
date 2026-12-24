package If_else;

import java.util.Scanner;

// Mentor notes: Ye program ternary operator se even/odd check karke ek hi line me result
// print karta hai. Upar comment me wahi kaam if-else se bhi dikhaya hai.
public class TernaryOperator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        // User se number liya.
        int num = input.nextInt();

//        if(num%2 == 0)System.out.println("Even ");
//        else System.out.println("Odd ");

        // condition ? sach : jhoot;
        // Ternary string choose karta hai: remainder 0 to Even, warna Odd. Brackets se pehle ternary evaluate hoga.
        System.out.print(num+" is "+((num%2==0) ? "Even" : "Odd")); //ternary operator
  }



}

/*
 * IMPORTANT CONCEPTS
 * 1. Ternary operator condition ? sach : jhoot format me hota hai aur ek value return karta
 *    hai, isliye print statement ke andar seedha use ho sakta hai.
 * 2. Yahan brackets important hain: bina brackets ke string concatenation pehle jud sakta
 *    hai aur condition galat ban sakti hai, kyunki + ki precedence ?: se zyada hai.
 * 3. Even check n % 2 == 0 negative numbers par bhi sahi hai, kyunki even negative ka
 *    remainder bhi 0 hota hai.
 * 4. Ternary sirf value choose karne ke liye best hai; agar dono cases me kai statements
 *    chalane hon to if-else zyada saaf rehta hai.
 * 5. Time Complexity: O(1). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does the ternary operator work in this program?
 * Ans. It checks num % 2 == 0. If true, it returns the string Even; otherwise it returns
 *      Odd, and that string is printed with the number.
 *
 * Q2. Why are brackets used around the ternary expression here?
 * Ans. Because the + operator has higher precedence than ?:, so brackets make sure the
 *      ternary is evaluated first and then joined with the string.
 *
 * Q3. Does this even-odd check work for negative numbers?
 * Ans. Yes, because an even negative number also gives remainder zero, so it correctly
 *      prints Even.
 *
 * Q4. Ternary or if-else: which one would you choose and why?
 * Ans. I use ternary when I only need to choose a value, and if-else when I need to execute
 *      multiple statements in each case.
 *
 * Q5. What is the time complexity of this program?
 * Ans. It is O(1), since it performs one modulus operation and one comparison.
 */
