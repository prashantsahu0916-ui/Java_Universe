package String;

public class NumberOfVowel02 {
    public static void main(String[] args) {
        String str = "prashant";
        int cunt = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                cunt++;
            }
        }
        System.out.println(cunt);
    }
}
