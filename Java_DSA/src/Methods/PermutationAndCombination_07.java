package Methods;

import java.util.Scanner;

public class PermutationAndCombination_07 {
    public static int fact(int x){
        int f =1;
        for(int i=1; i<=x; i++){
            f = f*i;
        }
        return f;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int r =  input.nextInt();

        int ncr = fact(n)/fact(r)*fact(n-r);
        int npr = fact(n)/fact(n-r);
        System.out.println(npr);
        System.out.println(ncr);
    }
}
