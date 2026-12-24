package Opps_02.first07;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye chaaro constructors ko use karke objects banata hai aur copy constructor ka effect dikhata hai.
 */

public class UseConsOvld07 {
    public static void main(String[] args) {
        ConsOvld07 obj1 = new ConsOvld07();
    ConsOvld07 obj2 = new ConsOvld07(10);
    ConsOvld07 obj3 = new ConsOvld07(4,5,7);
    ConsOvld07 obj4 = new ConsOvld07(obj3); // obj3 ki copy, lekin alag object
    obj1.show(); // 0,0,0 print hoga
    obj2.show();
    obj3.show();
    obj4.show();
    }
}

/*
IMPORTANT CONCEPTS:
- Output: obj1 -> 0,0,0 ; obj2 -> 10,10,10 ; obj3 -> 4,5,7 ; obj4 -> 4,5,7.
- obj4 aur obj3 alag objects hain; ek ko badalne se dusra nahi badlega (primitive fields copy hue hain).
- Ye assignment (obj4 = obj3) se alag hai, jahan dono ek hi object ko point karte.
- Indentation inconsistent hai lekin logic par asar nahi padta.
- Complexity O(1).

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is the output of this program?
A1. It prints 0,0,0 then 10,10,10 then 4,5,7 and again 4,5,7 for the copied object.
Q2. How is copy construction different from assignment?
A2. Copy construction creates a new independent object, while assignment makes two references point to the same object.
Q3. Which constructor runs for new ConsOvld07(10)?
A3. The single-argument constructor runs and sets length, breadth and height all to 10, like a cube.
Q4. If obj3 changes later, does obj4 change?
A4. No, because primitive values were copied into a separate object.
*/
