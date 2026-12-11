package Basic_Chije;

public class DivisionOfDataTypes {
    public static void main(String[] args) {
        double a = 5 / 2;
        System.out.println(a); // answer is 2 but why?

        /*
        int/int = int
        double/int = double
        int/double = double
        double/double = double
         */
        double b = 5.0 / 2.0;
        System.out.println(b);// ans is 2.5
    }
}
