package Opps_02.first09;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye array ko method me pass karke uska sum return karna dikhata hai (enhanced for loop ke saath).
 */

public class MyMath09 {
    public int sum(int [] brr){ // array ka reference aata hai, copy nahi
        int sum = 0;
        for(int x:brr){ // har element ek-ek karke x me
            sum+=x;
        }
        return sum;
    }

}

/*
IMPORTANT CONCEPTS:
- Array bhi object hai; reference pass hota hai, isliye method ke andar array badlo to caller ka array bhi badlega.
- Enhanced for (for-each) read-only traversal ke liye best hai; index chahiye to normal for use karo.
- Complexity: O(n) time, O(1) extra space.
- Edge cases: null array -> NullPointerException; empty array -> sum 0 return hoga.
- Overflow: bade values ka sum int range se bahar ja sakta hai; real code me long use karna safer hai.
- Method stateless hai, static bhi ho sakta tha.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is the time complexity of sum?
A1. It is O(n) because each element is visited once, with O(1) extra space.
Q2. How are arrays passed to methods in Java?
A2. By value of the reference, so the method works on the same array object as the caller.
Q3. When should we use enhanced for loop?
A3. When we only need to read each element and do not need the index.
Q4. What happens for an empty or null array?
A4. An empty array returns 0, while a null array throws NullPointerException.
Q5. What is the overflow risk here?
A5. Adding large ints can exceed the int range and wrap around; using long avoids that.
*/
