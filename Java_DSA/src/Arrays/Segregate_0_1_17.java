package Arrays;

// Mentor analysis: Two pointers se saare 0 left side aur saare 1 right side le jaye gaye hain.

public class Segregate_0_1_17 {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 0, 1, 0, 0, 0, 1, 1, 1, 0 ,1,0 ,1 ,0};
        int n = arr.length - 1;
        // i left se, j right se chalega.
        int i = 0, j = n;
        while (i < j) {
            if (arr[i] == 0) i++;
            else if (arr[j] == 1) j--;
            // Galat jagah wale 1 aur 0 ko swap kar do.
            else if (arr[i] == 1 && arr[j] == 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++; j--;
            }

        }
        for(int element : arr){
            System.out.print(element + " ");
        }
    }
    }

/*
 * IMPORTANT CONCEPTS
 * 1. Ye Dutch National Flag ka simple 0-1 version hai.
 * 2. Left pointer 0 par aage badhta hai, right pointer 1 par peeche aata hai.
 * 3. Assumption: array me sirf 0 aur 1 hain. Dusri value aaye to loop atak sakta hai.
 * 4. Time Complexity: O(n). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you segregate zeros and ones?
 * Ans. I use two pointers from both ends and swap a one on the left with a zero on the right.
 *
 * Q2. What assumption does this code make?
 * Ans. It assumes the array contains only zeros and ones.
 *
 * Q3. What is the time complexity?
 * Ans. It is O(n) because each pointer moves at most n steps.
 *
 * Q4. How much extra space is used?
 * Ans. Only O(1) extra space is used.
 */
