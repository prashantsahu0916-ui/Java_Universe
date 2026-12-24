package Binary_Search;
// Mentor analysis: Ye file GFG ke floor in sorted array problem ke liye placeholder hai. Floor matlab target ke barabar ya usse chhota sabse bada element; agar aisa element na ho to -1.

public class FloorOfArry_05 {
    //gfg
}

/*
 * IMPORTANT CONCEPTS
 * 1. Binary search me jab arr[mid] <= target ho, to mid ko possible answer save karke right me aur bada dhundho.
 * 2. arr[mid] > target ho to left side me jao.
 * 3. Ceil iska ulta hai: target ke barabar ya usse bada sabse chhota element.
 * 4. Target sabse chhote element se bhi chhota ho to floor exist nahi karta, -1 return hota hai.
 * 5. Time O(log n), space O(1) hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the floor of a value in a sorted array?
 * Ans. It is the largest element that is less than or equal to the given value.
 *
 * Q2. How do you find floor using binary search?
 * Ans. Whenever the middle element is less than or equal to the target, I store it as a possible answer and search in the right half.
 *
 * Q3. What is the difference between floor and ceil?
 * Ans. Floor is the largest element less than or equal to the target, while ceil is the smallest element greater than or equal to the target.
 *
 * Q4. When does floor not exist?
 * Ans. When the target is smaller than the smallest element of the array.
 */
