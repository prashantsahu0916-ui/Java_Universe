package Opps_02.first11;

/*
MENTOR ANALYSIS (Hinglish):
 * Ye method se array return karke ek saath do values (sum aur average) wapas bhejna dikhata hai.
 */

public class ArrayReturn11 {
    public double [] calculator(int [] brr){
        int sum = 0;
        for(int x:brr){
            sum+=x;
        }
        double ave = (double) sum/brr.length; // cast zaroori, warna integer division hota
        double [] arr = new double[2];
        arr[0]=sum;
        arr[1] = ave;
        return arr; // array ka reference return hota hai

    }

}

/*
IMPORTANT CONCEPTS:
- Java method ek hi value return karta hai; array return karke multiple values bhejna ek common trick hai.
- (double) cast na ho to sum/brr.length integer division hoga aur average galat (truncate) aayega.
- arr[0]=sum double me store hota hai (widening); bade sum par precision loss ho sakta hai.
- Edge case: empty array par brr.length 0 hoga, (double)sum/0 = NaN (0.0/0) - exception nahi aayega kyunki double division hai. Null par NPE.
- Behtar design: ek chhoti Result class/record return karna zyada readable aur type-safe hai.
- Complexity O(n) time, O(1) extra space (2-size array).

INTERVIEW QUESTIONS AND ANSWERS:
Q1. How can a Java method return multiple values?
A1. By returning an array or, better, an object of a class that holds those values.
Q2. Why is the (double) cast needed for average?
A2. Without it, integer division would truncate the result before assigning to double.
Q3. What happens if the array is empty?
A3. The average becomes NaN because it is double division by zero, which does not throw an exception.
Q4. What is a cleaner alternative to returning double[]?
A4. Returning a small dedicated class or record with named fields like sum and average.
*/
