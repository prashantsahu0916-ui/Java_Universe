package Array_01;

// Mentor notes: Ye program command line se numbers leta hai aur unka sum nikalta hai.
// Example run: java Exmapl2 10 20 30
public class Exmapl2 {
    public static void main(String[] args) {
        // args command line arguments ka String array hai.
        // Agar 2 se kam numbers diye, to program aage nahi badhega.
        if(args.length<2){
            System.out.println("please enter atlest 2 numbers 😊😊😊");

            // System.exit(0) program ko yahin terminate kar deta hai.
            // 0 ka matlab hai program normally/successfully band hua.
            System.exit(0);
        }
        /* we can also use below else without else niche bala bhi code run hoga lekin we can also
        terminate the program and run program without else so for temination (kill) we can't use break inside
        the if because break is only use in switch and loops so we use here very important static method
        of System class is exit because it is a static method it is called by class name System.exit()
        and it also take parameter bcz it is a paramertize method without it will throw error
        and parameter will be status code (0, 1) wherer 0 indicate succes and 1 indicate failure
        and java store these code for future as a information
        here we use 0
         */

            // Sum ki starting value 0 hai.
            int sum =0;

            // Har command line argument ko ek-ek karke process karo.
            for(int i=0;i<args.length;i++){

                // args[i] String hai, isliye Integer.parseInt() se int me convert kiya.
                sum= sum + Integer.parseInt(args[i]);
            }

            // Final sum print kar diya.
            System.out.println( "sum is '+' " +sum);
        }
    }

/*
 * IMPORTANT CONCEPTS
 * 1. Command line arguments program run karte time diye jate hain aur main method
 *    ke String[] args parameter me milte hain.
 * 2. Command line se aane wale saare arguments by default String hote hain,
 *    chahe hum number hi kyun na dein.
 * 3. Integer.parseInt() String ko int me convert karta hai. Agar argument number
 *    nahi hai, jaise "abc", to NumberFormatException aayega.
 * 4. args.length batata hai ki total kitne command line arguments diye gaye hain.
 * 5. System.exit(status) JVM ko terminate kar deta hai. Status 0 normally
 *    successful termination ko dikhata hai, non-zero status error ko.
 * 6. break sirf loop aur switch ke andar use hota hai. Sirf if block se program
 *    band karna hai to return ya System.exit() use kar sakte hain.
 * 7. Is program me validation hai: kam se kam 2 numbers hone chahiye. Lekin ye
 *    validation ye check nahi karta ki diye gaye arguments valid numbers hain ya nahi.
 * 8. Time Complexity: O(n), kyunki har argument ek baar process hota hai.
 *    Space Complexity: O(n) for the args array jo JVM provide karta hai;
 *    extra variables ke hisaab se auxiliary space O(1) hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What are command line arguments in Java?
 * Ans. Command line arguments are values passed to a Java program at runtime,
 *      and they are received in the String array parameter of the main method.
 *
 * Q2. Why is the main method parameter of type String array?
 * Ans. It is a String array because command line inputs are received as text,
 *      and the program can convert them to other types when required.
 *
 * Q3. What does Integer.parseInt() do?
 * Ans. Integer.parseInt() converts a numeric String into a primitive int value.
 *
 * Q4. What happens if parseInt() receives a non-numeric string?
 * Ans. It throws NumberFormatException because the string cannot be converted
 *      into an integer.
 *
 * Q5. What is the use of System.exit(0)?
 * Ans. System.exit(0) terminates the JVM, and status code zero indicates
 *      normal or successful termination.
 *
 * Q6. Can we use break inside an if block to stop the program?
 * Ans. No, break can be used only inside loops and switch statements. To stop
 *      execution from an if block, we can use return or System.exit().
 */
