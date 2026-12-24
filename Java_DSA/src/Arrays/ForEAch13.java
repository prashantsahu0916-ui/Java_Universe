package Arrays;

// Mentor analysis: Enhanced for loop se array print kiya gaya hai aur dikhaya gaya hai ki element badalne se original array nahi badalta.

public class ForEAch13 {
    public static void main(String[] args) {
        int[] arr = {5, 6, 7, 8, 9, 10};
        // Har baar element me array ki ek value copy hoti hai.
        for (int element : arr) {
            System.out.print(element+" ");     //only use display the element of the arry
        }
        System.out.println();
        for(int element : arr){
            // Sirf local copy badli, arr ke andar change nahi hua.
            element  = element + 1; //arry ke element ki copy banti hai to yaha se arry me koi change nahi hoga
            System.out.print(element+" ");
        }
        for(int element : arr){
            System.out.print(element+" ");
        }
    }

}

/*
 * IMPORTANT CONCEPTS
 * 1. For-each loop traversal ke liye simple hai, lekin index available nahi hota.
 * 2. Primitive element copy hota hai, isliye element ko assign karne se array update nahi hota.
 * 3. Agar index chahiye ya element update karna hai to normal for loop better hai.
 * 4. Time Complexity: O(n). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is an enhanced for loop?
 * Ans. It is a loop that iterates over each element of an array or collection without explicitly using an index.
 *
 * Q2. Can we update array elements using for-each?
 * Ans. For primitive arrays, no, because the loop variable holds a copy of the value.
 *
 * Q3. When should we prefer a normal for loop?
 * Ans. When we need the index, reverse traversal, or modification of elements.
 *
 * Q4. What is the time complexity of traversing an array?
 * Ans. It is O(n) because every element is visited once.
 */
