package Recursion;

import java.util.Scanner;

public class OneToNByGlobal4 {
    static int n;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        n = input.nextInt();
        print(1);

    }
    static void print(int x){
        if(x>n) return;
        System.out.println(x);
        print(x+1);
    }
}
