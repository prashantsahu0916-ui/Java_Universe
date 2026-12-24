package If_else;

import java.util.Scanner;

// Mentor notes: Ye program selling price aur cost price compare karke profit, loss ya no-
// profit-no-loss batata hai, amount ke saath.
public class ProfitLoss {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the selling price");
        // Selling price (bechne ki keemat) li.
        int sp = input.nextInt();
        System.out.println("Enter the cost price");
        // Cost price (kharidne ki keemat) li.
        int cp = input.nextInt();

        // SP zyada hai to profit, barabar hai to kuch nahi, warna loss.
        if (sp > cp) System.out.println("profit " + (sp - cp));
        else if (sp == cp) System.out.println("noting loss orr profit");
        else System.out.println("loss :" +(cp-sp));

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Profit = SP - CP jab SP > CP ho. Loss = CP - SP jab CP > SP ho. Dono barabar hon to no
 *    profit, no loss.
 * 2. else-if ladder teeno cases ko ek-ek karke check karta hai; aakhri else ka matlab hai
 *    bacha hua case, yani loss.
 * 3. String ke saath + lagane se number string me jud jata hai (concatenation), jaise
 *    "profit " + (sp - cp). Brackets zaroori hain warna pehle string jud jayegi aur
 *    subtraction galat hoga.
 * 4. Edge case: negative ya zero price real life me valid nahi hai; achhe program me input
 *    validation lagana chahiye.
 * 5. Profit percentage nikalna ho to formula hai (profit / CP) * 100, lekin int division se
 *    bachne ke liye double use karna padega.
 * 6. Time Complexity: O(1). Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you calculate profit and loss?
 * Ans. If the selling price is greater than the cost price, profit is SP minus CP. If the
 *      cost price is greater, loss is CP minus SP. If they are equal, there is no profit
 *      and no loss.
 *
 * Q2. Why are brackets used in "profit " + (sp - cp)?
 * Ans. Because + with a string means concatenation. The brackets make sure subtraction
 *      happens first, and then the result is joined with the string.
 *
 * Q3. How would you calculate profit percentage?
 * Ans. Profit percentage is profit divided by cost price, multiplied by 100. I would use
 *      double to avoid integer division errors.
 *
 * Q4. What input validation should this program have?
 * Ans. Prices should not be negative, so the program should reject negative selling or cost
 *      prices with a proper message.
 *
 * Q5. What is the time complexity of this program?
 * Ans. It is O(1), because it only does a few comparisons and one subtraction.
 */
