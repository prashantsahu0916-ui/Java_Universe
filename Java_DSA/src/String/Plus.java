package String;
// Mentor analysis: Ye program String me + operator ka behaviour dikhata hai. String ke saath kuch bhi jodo to result string ban jata hai, aur expression left-to-right evaluate hota hai, isliye bracket lagane se answer badal jata hai.

import java.sql.SQLOutput;

public class Plus {
    public static void main(String[] args) {
        String a = "bhakti";
        a += "hi shakti hai";  // string me string jud gaya, nayi string bani
        System.out.println(a);
        a += 10;
        System.out.println(a);
        a += 'T';
        System.out.println(a);
        a += '\n';
        a += 'l';
        System.out.println(a);

        // if we add integer in string it becoms all string

        //sout("prashant"+10+20) print hoga prashant1020 --> left to right rule
        System.out.println("krutika" + (10 + 20));
        System.out.println("krutika" + 10 + 20);
        System.out.println(10 + "krutika" + 20);
        System.out.println(10 + 20 + "krutika");
//        System.out.println(20+'A'+"krutika"); char or int me int hota hai
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. String + int/char karne par dusri value string me convert hokar jud jati hai.
 * 2. Left-to-right rule: "krutika" + 10 + 20 = krutika1020, lekin "krutika" + (10+20) = krutika30.
 * 3. 10 + 20 + "krutika" = 30krutika, kyunki pehle do int judte hain, phir string banta hai.
 * 4. char + int karne par char ka ASCII/Unicode value judta hai, jaise 'A' + 20 = 85.
 * 5. Loop me baar-baar + se string jodna slow hai kyunki har baar nayi string banti hai; wahan StringBuilder use karo.
 * 6. Ek concatenation O(n) hai jahan n result ki length hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What happens when you add an int to a String?
 * Ans. The int is converted to a string and concatenated, so the result is a String.
 *
 * Q2. Why does "a" + 10 + 20 print a1020?
 * Ans. Because evaluation is left to right: first "a" + 10 becomes a10, then adding 20 gives a1020.
 *
 * Q3. How do you get a30 instead?
 * Ans. By using brackets: "a" + (10 + 20) first adds the numbers, then concatenates.
 *
 * Q4. Why is StringBuilder preferred in loops?
 * Ans. Repeated concatenation creates many intermediate String objects, while StringBuilder modifies the same buffer.
 */
