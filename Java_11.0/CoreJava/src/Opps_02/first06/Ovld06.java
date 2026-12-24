package Opps_02.first06;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye file method overloading dikhati hai: ek hi naam show(), lekin parameter type alag-alag.
 * Compiler call ke argument type se sahi version choose karta hai.
 */

public class Ovld06 {
    public void show(int data) { // int wala version
        System.out.println("In show with int :" + data);

    }
    public void show(short data) {
        System.out.println("In show with short :" + data);

    }
    public void show(long data) {
        System.out.println("In show with long :" + data);

    }
    public void show(float data) {

        System.out.println("In show with float :" + data);
    }
    public void show(String data) { // String wala version
        System.out.println("In show with string :" + data);

    }

}

/*
IMPORTANT CONCEPTS:
- Overloading = same method name, different parameter list (type/count/order). Sirf return type badalna kaafi nahi hai.
- Ye compile-time polymorphism hai; compiler binding compile time par decide karta hai.
- Widening order yaad rakho: byte -> short -> int -> long -> float -> double; char -> int.
- Exact match na mile to sabse nazdeek wider type chuna jata hai, narrowing automatic nahi hoti.
- Ambiguity: agar do overloads equally applicable hon (jaise show(long,float) aur show(float,long) ko show(1,1)), compile error aata hai.
- Complexity: har method O(1) time, O(1) extra space.
- Edge case: show(null) yahan String me jayega kyunki sirf ek reference type hai; do reference overloads hon to ambiguity ho sakti hai.

INTERVIEW QUESTIONS AND ANSWERS:
Q1. What is method overloading?
A1. Method overloading means defining multiple methods with the same name but different parameter lists in the same class.
Q2. Can we overload by changing only the return type?
A2. No. The compiler cannot distinguish methods by return type alone, so it gives a compile-time error.
Q3. Is overloading compile-time or runtime polymorphism?
A3. Overloading is compile-time polymorphism because the compiler selects the method from the argument types.
Q4. What happens if no exact match exists?
A4. Java applies widening conversion and picks the most specific applicable method, for example char widens to int.
Q5. Why is overloading useful?
A5. It gives one intuitive name for similar operations on different data types, improving readability.
*/
