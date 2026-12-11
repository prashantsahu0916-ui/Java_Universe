package Arrays;

import java.util.Collections;
import java.util.Vector;

public class Adding_One20 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,8,9};
        System.out.println(addOne(arr));
    }
     public static Vector<Integer> addOne(int[] arr) {
        Vector<Integer>  ans = new Vector<>();
        int n = arr.length;
        int carry = 1;
        for (int i = n - 1; i >= 0; i--) {
            if(arr[i]+carry <= 9){
                ans.add(arr[i]+carry);
                carry = 0;
            }
            else{   //JAB  10 ho jaye value me
                ans.add(0);
                carry = 1;
            }
        }
        if(carry == 1) ans.add(1);   //staring me 10 hone ke karan 0 ho jaye or carry 1 bach jaye ex 999 so 1000
        Collections.reverse(ans);
        return ans;

        /// home work in array video 6 hour se pahle isi ke niche bo karna hai tujhe ajj 6 dec hai
    }

}
