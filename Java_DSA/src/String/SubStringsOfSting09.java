package String;
// Mentor analysis: Ye program substring() ke dono versions dikhata hai. substring(3) index 3 se end tak 'shankar' deta hai, substring(0,3) index 0 se 2 tak 'Jai' deta hai kyunki end index exclusive hota hai.

public class SubStringsOfSting09 {
    public static void main(String[] args) {
        String str = "Jaishankar";  // example string
        System.out.println(str.substring(3));  //print shankar
        System.out.println(str.substring(0,3)); //print -> Jai

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. substring(begin) begin index se string ke end tak ka hissa deta hai.
 * 2. substring(begin, end) me end index exclusive hai: characters begin se end-1 tak milte hain.
 * 3. Substring ki length = end - begin hoti hai.
 * 4. Galat index (negative, length se bada, ya begin > end) par StringIndexOutOfBoundsException aata hai.
 * 5. Substring nayi string banata hai, time aur space dono O(k) hain jahan k substring ki length hai.
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What does substring(3) return?
 * Ans. It returns the part of the string starting from index 3 up to the end.
 *
 * Q2. Why does substring(0,3) return only 3 characters?
 * Ans. Because the end index is exclusive, so characters from index 0 to 2 are returned.
 *
 * Q3. What exception occurs for invalid substring indexes?
 * Ans. StringIndexOutOfBoundsException is thrown for invalid begin or end indexes.
 *
 * Q4. What is the time complexity of substring()?
 * Ans. It is O(k) where k is the length of the substring created.
 */
