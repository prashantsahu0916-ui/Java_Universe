package Binary_Search;
// Mentor analysis: Ye file GFG ke first and last occurrence problem ke liye placeholder hai. Sorted array me target ki pehli aur aakhri position nikalni hai, dono binary search se.

public class FirstAndLastOccurrences02 {
    //gfg
}

/*
 * IMPORTANT CONCEPTS
 * 1. Pehla binary search first occurrence ke liye: milne par answer save karke left me jao.
 * 2. Dusra binary search last occurrence ke liye: milne par answer save karke right me jao.
 * 3. Count chahiye to last - first + 1 kar do, agar element present hai.
 * 4. Linear scan O(n) hoga, binary search approach O(log n) hai — yahi is problem ka point hai.
 * 5. Element absent ho to {-1, -1} return hota hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you find first and last occurrence in a sorted array?
 * Ans. I run binary search twice: once biased to the left for the first occurrence and once biased to the right for the last occurrence.
 *
 * Q2. How do you count occurrences from first and last index?
 * Ans. Count equals last index minus first index plus one.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(log n) because both searches are binary searches.
 *
 * Q4. What do you return if the element is not present?
 * Ans. We return minus one for both positions.
 */
