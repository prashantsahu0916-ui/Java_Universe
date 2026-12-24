package Arrays;

// Mentor analysis: ArrayList ke add, get, set, remove, reverse aur traversal operations practice kiye gaye hain.

import java.util.ArrayList;
import java.util.Collections;

/// array mai size fix hota hai lekin isme size ko increse kar sakte hai
public class ArraylistInJavaBasic19 {
    public static void main(String args[]) {
        ArrayList<Integer> arr = new ArrayList<Integer>();
        arr.add(1);
        arr.add(16);
        arr.add(9);

        System.out.println(arr.get(1)); //arr[1]
        arr.set(0,916); //arr[0] = 916

        System.out.println(arr);   //Array list print ho jayegi  //NOT TRAVERSING THE ARRAY BY OURSELVES

        int n  = arr.size();   // n = arr.length
        for(int j=0;j<n;j++){
            System.out.print(arr.get(j)+" ");
        }
        System.out.println();
        for(int ele : arr) System.out.print(ele+" "); //same
          System.out.println();

        // 916 16 9
        arr.add(10); //916 16 9 10
        // Index 0 par add karne se baaki elements right shift honge.
        arr.add(0, 1); // 1 916 16 9 10
        System.out.println(arr);
        // Last index remove kiya; size dynamic hai isliye size() dobara liya.
        arr.remove(arr.size()-1);
        // last elemnt ko remove karna hai to lekin apn ne n ki jagah arr.size likhe kyuki arrlist me chhed chad kiye hai to size change ho gaya hai
        System.out.println(arr); // 1 916 16 9

        // for reverse 1 build in \
        Collections.reverse(arr);
        System.out.println(arr);

        // apna tarika se
        int i = 0 , j=arr.size()-1;
        while(i<j){
            int temp = arr.get(i);
            //arr.get(i) = arr.get(j) this not valid
            // get se value padho, set se value badlo.
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;j--;
        }
        System.out.println(arr);

        // ArrayList of another data type
        ArrayList<Character> arr2 = new ArrayList<>();
        arr2.add('a');
        arr2.add('b');
        System.out.println(arr2);
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. ArrayList dynamic size ki list hai; andar array hota hai aur zarurat par bada ho jata hai.
 * 2. ArrayList me primitive int ki jagah wrapper Integer use hota hai, autoboxing kaam karta hai.
 * 3. Beech me add/remove karne par elements shift hote hain, isliye O(n) lag sakta hai; end par add amortized O(1) hai.
 * 4. remove(index) aur remove(object) alag hain; Integer list me ye confusion common hai.
 * 5. Traversal Time: O(n). Extra Space: O(n) list ke liye.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is the difference between an array and ArrayList?
 * Ans. An array has fixed length, while ArrayList can grow and shrink dynamically and provides many utility methods.
 *
 * Q2. Why does ArrayList use Integer instead of int?
 * Ans. ArrayList stores objects, so it uses the Integer wrapper class; autoboxing converts int values automatically.
 *
 * Q3. What is the cost of inserting at index zero?
 * Ans. It is O(n) because existing elements must shift to the right.
 *
 * Q4. How do get and set work in ArrayList?
 * Ans. get(index) returns the element at that index, and set(index, value) replaces it.
 */
