package String;
// Mentor analysis: Ye file most frequent character nikalne ke liye placeholder hai, GFG problem. Do methods note kiye hain, jinme frequency array wala main hai: har character ki ginti rakho, phir sabse zyada count wala character answer hai.

public class MostFrequentcharacter14 {
    //gfg
    //2 method
    //Frequency array
}

/*
 * IMPORTANT CONCEPTS
 * 1. Frequency array approach: size 26 (lowercase) ya 256 (ASCII) ka array banao, har character par count badhao.
 * 2. Phir array scan karke maximum count wala index nikalo; character = (char)(index + 'a').
 * 3. Time O(n) hai aur space O(1) hai kyunki array ka size fixed rehta hai.
 * 4. Tie ho to problem ke hisaab se pehla ya sabse chhota character return karna pad sakta hai — statement dhyan se padho.
 * 5. Uppercase + lowercase dono hon to size bada rakho ya HashMap use karo.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find the most frequent character in a string?
 * Ans. I build a frequency array of characters and then pick the character with the maximum count.
 *
 * Q2. What is the time and space complexity?
 * Ans. Time is O(n) and space is O(1) because the frequency array has a fixed size.
 *
 * Q3. How do you convert an index back to a character?
 * Ans. By adding the base character, for example (char)(index + 'a') for lowercase letters.
 *
 * Q4. When would you use a HashMap instead of a frequency array?
 * Ans. When the character set is large or unknown, like Unicode, a HashMap is more suitable.
 */
