package Recursion;

public class GlobalVaribels03 {
    static int x = 0;
    public static void main(String[] args) {
        fun();
        System.out.println(x);
        int x = 9;                         // if we have made local variable with the name as globel varible so than the local  varibel will be prioritice
        System.out.println(x);
    }
    public static void fun(){
        x = 10;
    }
}
