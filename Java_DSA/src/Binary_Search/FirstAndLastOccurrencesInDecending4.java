package Binary_Search;
// Mentor analysis: Ye file descending sorted array me first aur last occurrence ke liye placeholder hai, GFG homework. Logic wahi hai, bas comparisons ulta ho jate hain kyunki array bade se chhote order me hai.

public class FirstAndLastOccurrencesInDecending4 {
    //homework in gfg

}

/*
 * IMPORTANT CONCEPTS
 * 1. Descending array me mid se bada target left side me hoga, chhota target right side me — ascending ka ulta.
 * 2. First occurrence ke liye milne par left me jao, last ke liye right me, ye hissa same rehta hai.
 * 3. Galti aam taur par comparison ulta karne me hoti hai; pehle ek chhota example bana kar dry run karo.
 * 4. Time O(log n), space O(1) hai.
 * 5. Element na mile to -1, -1 return karo.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How does binary search change for a descending array?
 * Ans. The comparisons are reversed: a larger target lies on the left side and a smaller target on the right side.
 *
 * Q2. Does the first and last occurrence logic change?
 * Ans. No, after finding the target we still move left for the first occurrence and right for the last occurrence.
 *
 * Q3. What is the time complexity?
 * Ans. It remains O(log n).
 *
 * Q4. What is the common mistake in this problem?
 * Ans. Forgetting to reverse the comparison conditions for descending order.
 */
