package Arrays;

// Mentor analysis: User se array aur target lekar linear search se element dhoondhne ki koshish ki gayi hai.

import java.util.Scanner;

public class LinearSearch11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter arr size:");
        int x = sc.nextInt();
        int[] arr = new int[x];
        System.out.println("Enter arr elements:");
        for (int i = 0; i < x; i++) {
            arr[i] = sc.nextInt();
        }
            System.out.println("Enter the serching Element:");
            int target = sc.nextInt();

            // Flag batayega target mila ya nahi.
            boolean flag = false;

            for (int j = 0; j < arr.length; j++) {
                // Dhyaan do: neeche wala break bina braces ke hai.
                if (arr[j] == target) flag = true;
                break;
            }

            if (flag == false) System.out.println("Not Found");
            else System.out.println("Found");
        }
    }

/*
 * IMPORTANT CONCEPTS
 * 1. Linear search har element ko ek-ek karke target se compare karta hai; sorted array zaruri nahi.
 * 2. BUG: break if ke bahar hai, isliye loop pehle element ke baad hi ruk jata hai. Matlab sirf arr[0] check hota hai.
 * 3. Sahi logic me break sirf tab hona chahiye jab target mil jaye.
 * 4. Negative size par NegativeArraySizeException aayega.
 * 5. Sahi linear search Time: O(n), Space: O(1). Is code me bug ke karan sirf pehla element check hota hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is linear search?
 * Ans. Linear search checks elements one by one from the beginning until the target is found or the array ends.
 *
 * Q2. Does linear search require a sorted array?
 * Ans. No, linear search works on both sorted and unsorted arrays.
 *
 * Q3. What is the bug in this code?
 * Ans. The break statement is outside the if block, so the loop stops after checking only the first element.
 *
 * Q4. What is the time complexity of linear search?
 * Ans. In the worst case it is O(n), and the extra space is O(1).
 */
