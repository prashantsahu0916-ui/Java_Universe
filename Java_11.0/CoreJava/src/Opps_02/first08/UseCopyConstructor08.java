package Opps_02.first08;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye dikhata hai ki obj2 ke method se obj1 pass karne par obj1 ki values badal jati hain.
 */

public class UseCopyConstructor08 {
    public static void main(String[] args) {
        CopyConstructor08 obj1 = new CopyConstructor08();
        obj1.setData(1,2);
        System.out.println("Before increment");
        obj1.showData();
        CopyConstructor08 obj2 = new CopyConstructor08();
        obj2.incrementData(obj1); // obj1 ka reference gaya, copy nahi bani
        System.out.println("After increment");
        obj1.showData(); // ab 2,3 print hoga
    }
}

/*
IMPORTANT CONCEPTS:
- Output: Before increment -> 1,2 ; After increment -> 2,3.
- obj2 sirf method call karne ke kaam aaya; badla obj1 hai kyunki uska reference pass hua.
- Ye copy constructor ka demo nahi hai - koi naya object copy nahi bana.
- Agar sach me copy chahiye hoti to new CopyConstructor08(obj1) jaisa constructor likhna padta.
- Complexity O(1).

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is the output?
A1. It prints 1,2 before increment and 2,3 after increment.
Q2. Why did obj1 change when the method was called on obj2?
A2. Because obj1's reference was passed as an argument, and the method modified the object that reference points to.
Q3. Does this program create a copy of obj1?
A3. No, no copy is created; the same object is modified through the passed reference.
Q4. How would you make a real copy?
A4. Write a copy constructor that takes an object and copies its fields into a new object.
*/
