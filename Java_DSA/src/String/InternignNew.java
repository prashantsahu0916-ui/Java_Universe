package String; //10

public class InternignNew {
    public static void main(String[] args) {
//        String str1 = "abc";
//        String str2 = "abc";
//        System.out.println(str1 == str2);   // ture

        String str1 = new String("abc");
        String str2 = new String("abc");
        System.out.println(str1 == str2);   // false   // addrace compare
        // if we compare chrater than it will ture
        // so here we  use fun
        System.out.println(str1.equals(str2)); // ture

    }
}
