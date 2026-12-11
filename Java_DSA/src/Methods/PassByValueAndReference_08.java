package Methods;

public class PassByValueAndReference_08 {
    public static void change(int x){

        x=10;
    }
    public static void main(String[] args) {
        int x =6;
        System.out.println(x);
        change(x);  // bcz value is pass 6 is pass not variable both are different
        System.out.println(x);

    }
}


//output will  6 6 not 6 10