package Arrays;

import java.util.Arrays;

public class ShallowCopyDeepCopy8 {
    public static void main(String[] args) {
        //Shallow copy
        int[] x= {1,2,3,4};
//        int[] y = x;
//        y[0] = 100;
//        System.out.println(y[0]); //chnage ho jayega

        //Deep copy
        int[] z = Arrays.copyOf(x,x.length);
        System.out.println(z[0]);
        z[0]=10;          //yaha change nahi hoti
        System.out.println(z[0]);
        System.out.println(x[0]);
    }
}
