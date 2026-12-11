package Arrays;

import java.util.Scanner;


public class PassingArrayToMethod7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] x= {1,2,3,4};
        System.out.println(x[2]); //print hoga 3
        change(x);
        System.out.println(x[2]); //print hoga 6 array mai change ho jata hai pass by refrance concept
    }
   public static void change(int[] y){

        y[2]=6;
    }
}
