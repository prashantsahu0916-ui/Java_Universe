package Arrays;

// Mentor analysis: Array ki basics — declaration, indexing, value update aur fixed size — is file me dikhayi gayi hain.

public class Array_01 {
    public static void main(String[] args) {
        int [] a = {1, 2, 3};
     //array i sa linear data structure;

        //indexing
        System.out.println(a[0]); //print 1

        //updation elements - mutability
        // Array ke element ki value badli ja sakti hai.
        a[0]=10; //access
        System.out.println(a[0]);
        //intilization
        // Size 4 fixed hai, valid index 0 se 3 tak.
        int [] arr = new int[4];   //4 size ka array | 0 to 3
        arr[0]=10;
        arr[1]=20;
        arr[2]=30;
        arr[3]=40;
    }
}



/*
 * IMPORTANT CONCEPTS
 * 1. Array same type ke elements ko ek saath store karta hai aur index 0 se start hota hai.
 * 2. Array ka size fixed hota hai, lekin uske elements mutable hote hain.
 * 3. new int[4] ke sab elements pehle 0 hote hain, phir values assign ki gayi hain.
 * 4. Galat index par ArrayIndexOutOfBoundsException aata hai.
 * 5. Access/update Time: O(1). Space: O(n).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is an array in Java?
 * Ans. An array is a fixed-size data structure that stores multiple values of the same type under one name.
 *
 * Q2. Why does array indexing start from zero?
 * Ans. The index represents the offset from the starting address, so the first element has offset zero.
 *
 * Q3. Can we change an array element after creation?
 * Ans. Yes, elements are mutable, but the array length cannot be changed.
 *
 * Q4. What is the default value of an int array?
 * Ans. Every element of a newly created int array is initialized to zero.
 */
