package String;
// Mentor analysis: Ye program StringBuilder se string reverse karta hai, phir two-pointer swap se dobara reverse karke original wapas lata hai, aur deleteCharAt, insert, delete jaise methods dikhata hai.

public class ReverseStringBuilder12 {
    public static void main(String[] args) {
        String s = "Nandini";
        System.out.println(s);
        StringBuilder sb = new StringBuilder(s);
        // ese bhi string de sakte hai
        sb.reverse();  // StringBuilder ko ulta kar diya
        System.out.println(sb);
        // desi jugad
        int i = 0, j= sb.length()-1;
        while(i<=j){
            char temp1 = sb.charAt(i);
            char temp2 = sb.charAt(j);
            sb.setCharAt(i, temp2);
            sb.setCharAt(j,temp1 );
            i++;j--;
        }
        System.out.println(sb);

        // fordelete
        sb.deleteCharAt(2);
        System.out.println(sb);
        //insert
        sb.insert(2,'a');
        System.out.println(sb);

        sb.delete(2,6); // 2 se 5 tak spelling delete kar dega
        // Collection.sort(sb); -->> does not work in it
    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. StringBuilder mutable hai, isliye reverse(), insert(), delete() usi object me change karte hain.
 * 2. sb.reverse() built-in hai aur O(n) time leta hai; manual two-pointer swap bhi O(n) hai.
 * 3. deleteCharAt(2) sirf index 2 ka character hatata hai; delete(2,6) index 2 se 5 tak hatata hai kyunki end index exclusive hota hai.
 * 4. insert(2,'a') character ko index 2 par ghusa deta hai, baaki characters right shift ho jate hain.
 * 5. Collections.sort() StringBuilder par kaam nahi karta kyunki wo Collection nahi hai.
 * 6. Galat index par StringIndexOutOfBoundsException aata hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you reverse a string in Java?
 * Ans. I can use StringBuilder's reverse() method, or manually swap characters using two pointers.
 *
 * Q2. What is the difference between deleteCharAt() and delete()?
 * Ans. deleteCharAt() removes one character at an index, while delete(start, end) removes a range where end is exclusive.
 *
 * Q3. Why use StringBuilder instead of String for modifications?
 * Ans. StringBuilder is mutable, so changes happen in the same object without creating new strings every time.
 *
 * Q4. What is the time complexity of reversing a string?
 * Ans. It is O(n) because each character is moved once.
 */
