package Array_01;

import java.util.Scanner;

// Mentor notes: Ye program user se 5 numbers lekar array me store karta hai,
// phir unka sum aur average nikalta hai.
public class Example1 {
    public static void main(String[] args) {
        // 5 size ka int array banaya; starting me sab values 0 hoti hain.
        int [] arr = new int [5];

        // Keyboard se input lene ke liye Scanner object banaya.
        Scanner sc = new Scanner(System.in);

        // Loop array ke har index par jayega: 0, 1, 2, 3, 4.
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter number ");

            // User ka number current index par store kar diya.
            arr[i]=sc.nextInt();
        }

        // Sum ki starting value 0 rakhi hai.
        int sum=0;

        // Dusra loop array ko print karne aur sum nikalne ke liye hai.
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);

            // Har element ko sum me add karte jao.
            sum = sum +arr[i];

        }

        System.out.println("the sum is "+sum);

        // (double) cast isliye hai taaki average decimal me aaye, integer division na ho.
        System.out.println("avg is " + (double)sum/arr.length);


    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Array ek fixed-size data structure hai jisme same type ke multiple values
 *    ek hi variable me store hote hain.
 * 2. Array indexing 0 se start hoti hai. Size 5 hai to valid indexes 0 to 4 hain.
 * 3. arr.length array ki total capacity/size deta hai. Ye ek property hai, method nahi.
 * 4. new int[5] se int array ke sab elements default value 0 se initialize ho jate hain.
 * 5. Average ke liye (double) sum / arr.length likhna important hai. Agar dono int rahen,
 *    to integer division hoga aur decimal part cut jayega.
 * 6. Scanner input lene ke kaam aata hai. Real projects me use ke baad sc.close()
 *    karna achhi practice hai, lekin System.in band ho jata hai isliye chhote
 *    practice programs me aksar close nahi karte.
 * 7. Time Complexity: O(n), kyunki array ko constant number of times traverse kiya gaya hai.
 *    Space Complexity: O(n), kyunki n elements store karne ke liye array banaya gaya hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is an array in Java?
 * Ans. An array is a fixed-size data structure that stores multiple values of the
 *      same data type in contiguous memory locations, and each value is accessed
 *      using an index starting from zero.
 *
 * Q2. What is the default value of an int array in Java?
 * Ans. The default value of every element in an int array is zero.
 *
 * Q3. What is the difference between length and length()?
 * Ans. length is a property used with arrays, while length() is a method used
 *      with String objects.
 *
 * Q4. Why did you cast sum to double while calculating the average?
 * Ans. I cast sum to double to avoid integer division and to get the average
 *      value in decimal form.
 *
 * Q5. What happens if we access arr[5] in an array of size 5?
 * Ans. It will throw ArrayIndexOutOfBoundsException because the valid indexes
 *      are from 0 to 4.
 *
 * Q6. What is the time complexity of finding the sum of an array?
 * Ans. The time complexity is O(n) because we need to visit every element once.
 */
