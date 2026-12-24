package Binary_Search;
// Mentor analysis: Ye file LeetCode 441 (Arranging Coins) ke liye placeholder hai. Problem: n coins se staircase banao jahan k-th row me k coins lagte hain; complete rows ki sankhya nikalni hai. Binary search answer par lagta hai.

public class ArrangingCoins_08 {
    //leeetcode
}

/*
 * IMPORTANT CONCEPTS
 * 1. k rows ke liye total coins = k*(k+1)/2 hote hain; humein sabse bada k chahiye jiske liye ye n se zyada na ho.
 * 2. Answer monotonic hai: k badhne par coins badhte hain, isliye answer space par binary search lag sakta hai.
 * 3. mid*(mid+1)/2 calculate karte time overflow se bachne ke liye long use karo.
 * 4. Time O(log n), space O(1) hai; formula se O(1) solution bhi possible hai lekin binary search interview me safe hai.
 * 5. Edge case: n=0 ya 1 ho to answer 0 ya 1 hoga.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you solve the arranging coins problem?
 * Ans. I binary search the number of complete rows k such that k into k plus one divided by two is less than or equal to n.
 *
 * Q2. Why does binary search work here?
 * Ans. Because the required coins increase monotonically with the number of rows, so the answer space is sorted.
 *
 * Q3. How do you avoid overflow in the calculation?
 * Ans. By using long for the multiplication k into k plus one.
 *
 * Q4. What is the time complexity?
 * Ans. It is O(log n) because the search range halves in every step.
 */
