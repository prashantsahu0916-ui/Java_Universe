package Basic_Chije;

public class IncrementDecrement {
    public static void main(String[] args) {
        int x = 9;
        System.out.println(x);
        x++; // x = x + 1 or x += 1
        System.out.println(x);

        int y = 10;
        System.out.println(y++); // output will come 10 , post increment = first print(use) than increment
        System.out.println(y); // now output is 11

        System.out.println(++y);  // here output is 11 bcz increment in first

        int a = 10;
        int b = a++; // b = 10 and a becomes 11
        System.out.println(a); // opt is 11
        System.out.println(b); // opt is 10

        b = ++a; // here increment first so b is assigned as 11 and a also becomes 11

    }
}
