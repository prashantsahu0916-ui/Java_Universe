package String;
// Mentor analysis: Ye program dikhata hai ki Java pass-by-value hai. change(x) ke andar x ko 'Utkarsh' assign kiya, lekin bahar wala x 'raghav' hi rehta hai kyunki method ko reference ki copy milti hai, original variable nahi.

public class PassingStringToMethod03 {
    public static void change(String x){
        x = "Utkarsh";
    }
    public static void main(String[] args) {
        String x = "raghav";
        System.out.println(x);
        change(x);  // method ko reference ki copy jayegi
        System.out.println(x);
    }
}
//it is pass by value not pass by referance

/*
 * IMPORTANT CONCEPTS
 * 1. Java hamesha pass-by-value hai: primitive me value ki copy, object me reference ki copy jati hai.
 * 2. Method ke andar parameter ko nayi string assign karne se caller ka variable change nahi hota.
 * 3. Lekin agar object mutable ho (jaise StringBuilder ya array) aur method uske andar change kare, to wo change bahar dikhega.
 * 4. String immutable hai, isliye x = "Utkarsh" sirf local reference ko naye object par le jata hai.
 * 5. Output: pehle raghav, phir bhi raghav print hoga.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. Is Java pass-by-value or pass-by-reference?
 * Ans. Java is always pass-by-value; for objects, the value passed is a copy of the reference.
 *
 * Q2. Why does the string not change after the method call?
 * Ans. Because reassigning the parameter only changes the local copy of the reference, not the caller's variable.
 *
 * Q3. When can a method change the caller's data?
 * Ans. If the object is mutable, like an array or StringBuilder, modifying its contents inside the method is visible outside.
 *
 * Q4. What is the output of this program?
 * Ans. It prints raghav twice because the original reference remains unchanged.
 */
