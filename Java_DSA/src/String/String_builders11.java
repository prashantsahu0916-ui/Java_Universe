package String;
// Mentor analysis: Ye program StringBuilder ke basics dikhata hai: append, length, capacity, setCharAt aur toString. StringBuilder mutable hai isliye change usi object me hota hai, nayi string nahi banti.

public class String_builders11 {
    public static void main(String[] args) {
        StringBuilder s =new StringBuilder("nandini");  // mutable StringBuilder banaya
          System.out.println(s);
          s.append("nandini"); // isme isi me add hoga new string nahi banegi jab ki string me new string ban jati thi + se add karne me isme ye funtion se add karte hai
          System.out.println(s.length() + " "+ s.capacity());
          // initial capacity 16 hoti hai
        StringBuilder s2 = new  StringBuilder(20); // capacity bhi daal sakte hai

        s.setCharAt( 2,'A'); //2nd index me char change ho jayega ye esa string me nahi hota
        // usi me hua dusra nahi bana string me dusra banta hai
        System.out.println(s);




        // string me value deni ho to
        String t  = s.toString();
        System.out.println(t);

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. StringBuilder ki default capacity 16 hoti hai; string dekar banane par capacity = 16 + string length hoti hai.
 * 2. Capacity bhar jane par nayi capacity lagbhag double (2*old + 2) ho jati hai, isliye append amortized O(1) hai.
 * 3. length() current characters batata hai, capacity() total reserved jagah batata hai.
 * 4. setCharAt() kisi index ka character badal deta hai — ye String me possible nahi hai.
 * 5. StringBuilder thread-safe nahi hai; thread safety chahiye to StringBuffer use hota hai, lekin wo slow hai.
 * 6. toString() StringBuilder ko wapas String me badal deta hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is StringBuilder in Java?
 * Ans. It is a mutable sequence of characters used when we need to modify strings frequently without creating new objects.
 *
 * Q2. What is the difference between length and capacity?
 * Ans. Length is the number of characters currently present, while capacity is the total space reserved in the buffer.
 *
 * Q3. What is the default capacity of StringBuilder?
 * Ans. The default capacity is 16, and it grows automatically when needed.
 *
 * Q4. What is the difference between StringBuilder and StringBuffer?
 * Ans. StringBuffer is thread-safe because its methods are synchronized, while StringBuilder is faster but not thread-safe.
 */
