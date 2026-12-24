package String;
// Mentor analysis: Ye file LeetCode 242 (Valid Anagram) ke liye placeholder hai, abhi solution code nahi likha hai. Anagram matlab dono strings me same characters same frequency me hon, sirf order alag ho sakta hai, jaise 'listen' aur 'silent'.

public class Anagram13 {

    //leetcode 242
}

/*
 * IMPORTANT CONCEPTS
 * 1. Pehle length check karo: length alag hai to anagram ho hi nahi sakta.
 * 2. Best approach frequency array hai: pehli string ke characters count +1, dusri ke -1; end me sab zero hon to anagram hai.
 * 3. Sorting approach O(n log n) hai, frequency approach O(n) time aur O(1)/O(k) space (sirf 26 lowercase letters hon to fixed size) deta hai.
 * 4. Edge cases: empty strings anagram hain; uppercase/lowercase aur spaces ko problem statement ke hisaab se handle karna padta hai.
 * 5. Unicode characters hon to 26-size array kaam nahi karega, HashMap use karna padega.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is an anagram?
 * Ans. Two strings are anagrams if they contain the same characters with the same frequencies, only the order may differ.
 *
 * Q2. What is the best approach to check anagrams?
 * Ans. I use a frequency array: increment counts for the first string, decrement for the second, and check that all counts become zero.
 *
 * Q3. What is the time complexity of the frequency approach?
 * Ans. It is O(n) because both strings are traversed once.
 *
 * Q4. Why is sorting not the best approach?
 * Ans. Sorting takes O(n log n) time, while the frequency method solves it in linear time.
 */
