package Arrays;

import java.util.ArrayList;
import java.util.Collections;

/// array mai size fix hota hai lekin isme size ko increse kar sakte hai
public class ArraylistInJavaBasic19 {
    public static void main(String args[]) {
        ArrayList<Integer> arr = new ArrayList<Integer>();
        arr.add(1);
        arr.add(16);
        arr.add(9);

        System.out.println(arr.get(1)); //arr[1]
        arr.set(0,916); //arr[0] = 916

        System.out.println(arr);   //Array list print ho jayegi  //NOT TRAVERSING THE ARRAY BY OURSELVES

        int n  = arr.size();   // n = arr.length
        for(int j=0;j<n;j++){
            System.out.print(arr.get(j)+" ");
        }
        System.out.println();
        for(int ele : arr) System.out.print(ele+" "); //same
          System.out.println();

        // 916 16 9
        arr.add(10); //916 16 9 10
        arr.add(0, 1); // 1 916 16 9 10
        System.out.println(arr);
        arr.remove(arr.size()-1);
        // last elemnt ko remove karna hai to lekin apn ne n ki jagah arr.size likhe kyuki arrlist me chhed chad kiye hai to size change ho gaya hai
        System.out.println(arr); // 1 916 16 9

        // for reverse 1 build in \
        Collections.reverse(arr);
        System.out.println(arr);

        // apna tarika se
        int i = 0 , j=arr.size()-1;
        while(i<j){
            int temp = arr.get(i);
            //arr.get(i) = arr.get(j) this not valid
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;j--;
        }
        System.out.println(arr);

        // ArrayList of another data type
        ArrayList<Character> arr2 = new ArrayList<>();
        arr2.add('a');
        arr2.add('b');
        System.out.println(arr2);
    }
}
