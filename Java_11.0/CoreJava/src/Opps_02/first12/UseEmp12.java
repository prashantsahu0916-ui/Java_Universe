package Opps_02.first12;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye teen employees banakar auto ID 1,2,3 aur next ID 4 print karna dikhata hai.
 */

public class UseEmp12 {

public static void main(String[] args) {

    Emp12 e = new Emp12("Amit ", 40000);
    Emp12 e2 = new Emp12("tillu ", 40000.90);
    Emp12 e3 = new Emp12("pillu ", 40003); // isko id 3 milegi

    e.show();
    e2.show();
    e3.show();

    e.showNextId(); // 4 print hoga, kisi bhi object se call karo same result
}

}

/*
IMPORTANT CONCEPTS:
- Output IDs: Amit=1, tillu=2, pillu=3, next id=4.
- showNextId kisi bhi object se call karo, answer same hai kyunki nextId static/shared hai.
- Naamo me trailing space hai ("Amit ") - output me extra space dikhega, chhota data-quality point.
- Complexity O(1).

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What IDs are printed?
A1. Amit gets 1, tillu gets 2, pillu gets 3, and the next ID shown is 4.
Q2. Why does showNextId give the same result from any object?
A2. Because nextId is static and shared across all objects of the class.
Q3. What if a fourth employee is created?
A3. It automatically gets ID 4 and nextId becomes 5.
*/
