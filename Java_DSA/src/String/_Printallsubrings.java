package String;
// Mentor analysis: Ye program string 'Nandini' ke saare substrings print karta hai nested loop se. i start index hai, j end index hai jo i+1 se length tak jata hai; har line ek start index ke substrings dikhati hai.

public class _Printallsubrings {  //10
    public static void main(String[] args) {

        String str = "Nandini";
       for(int i=0; i<str.length(); i++){  // i substring ka start index hai
           for(int j=i+1; j<str.length()+1; j++){
               System.out.print(str.substring(i,j)+" ");
           }
           System.out.println( );
        }
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. n length ki string ke total substrings n*(n+1)/2 hote hain.
 * 2. j ko length tak (length+1 se kam) isliye rakha hai kyunki substring ka end index exclusive hota hai aur last character include karna hai.
 * 3. Nested loop ki wajah se total substrings O(n^2) hain, aur har substring banane me uski length ke barabar time lagta hai.
 * 4. Empty substring print nahi hota kyunki j hamesha i se bada hai.
 * 5. Space extra O(1) hai print karne ke liye, lekin har substring object O(k) space leta hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How many substrings does a string of length n have?
 * Ans. It has n multiplied by n plus one, divided by two substrings.
 *
 * Q2. Why does the inner loop go up to length?
 * Ans. Because substring's end index is exclusive, so j must reach length to include the last character.
 *
 * Q3. What is the time complexity of printing all substrings?
 * Ans. There are O(n squared) substrings, and creating each one takes time proportional to its length.
 *
 * Q4. What is the difference between substring and subsequence?
 * Ans. A substring is a continuous part of the string, while a subsequence can skip characters but keeps the order.
 */
