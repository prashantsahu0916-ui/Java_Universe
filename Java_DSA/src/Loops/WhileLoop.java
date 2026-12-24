package Loops;
//Generally use when condition is more than one
// Mentor notes: Ye program while loop se 0 se 9 tak print karta hai. Comment me wahi kaam
// for loop se bhi dikhaya hai, taaki dono ka farak samajh aaye.
public class WhileLoop {
    public static void main(String[] args) {
        // While loop me initialization loop se pehle khud karna padta hai.
//        for (int i=0; i<10; i++){
//            System.out.println(i);
//        }
//
        int i=0;
        // Condition pehle check hoti hai; true hai to body chalegi.
        while(i<10){
            System.out.println(i);
            // Update body ke andar khud likhna padta hai; ye bhool gaye to infinite loop ban jayega.
            i++;
        }


//
   //     int i=0;
//        for(;i<10;)
//        {
//            System.out.println(i);
//            i++;
//        }
    }

}

/*
 * IMPORTANT CONCEPTS
 * 1. While loop ke teen hisse alag-alag jagah hote hain: initialization pehle, condition
 *    while me, update body ke andar. For loop me teeno ek hi line me hote hain.
 * 2. Update (i++) bhoolna while loop ki sabse common galti hai: condition kabhi false nahi
 *    hogi aur infinite loop chalega.
 * 3. For loop tab best hai jab iterations pehle se pata hon (counting). While loop tab best
 *    hai jab condition par rukna ho aur iterations pehle se na pata hon, jaise digit wale
 *    programs me n != 0.
 * 4. Comment me dikhaya hai ki for loop ke hisse khali chhod kar use while jaisa bhi bana
 *    sakte hain: for (; i < 10;) - lekin aisa code readability kharab karta hai.
 * 5. Yahan 0 se 9 tak total 10 numbers print hote hain kyunki condition i < 10 hai.
 * 6. Time Complexity: O(n), yahan 10 iterations. Space Complexity: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the difference between for and while loops?
 * Ans. In a for loop, initialization, condition and update are written together in one
 *      line. In a while loop, initialization is before the loop and the update is inside
 *      the body.
 *
 * Q2. When should we prefer a while loop?
 * Ans. When the number of iterations is not known in advance and the loop depends on a
 *      condition, for example processing digits until the number becomes zero.
 *
 * Q3. What causes an infinite loop in a while loop?
 * Ans. Forgetting to update the loop variable inside the body, so the condition never
 *      becomes false.
 *
 * Q4. How many numbers does this program print?
 * Ans. It prints 10 numbers, from 0 to 9, because the condition is i < 10.
 *
 * Q5. Can a for loop be written like a while loop?
 * Ans. Yes, the parts of a for loop are optional, so for (; i < 10;) works like a while
 *      loop, but it hurts readability.
 */
