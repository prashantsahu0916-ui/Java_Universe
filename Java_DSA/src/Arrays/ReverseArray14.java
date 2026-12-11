package Arrays;

import static java.util.Collections.swap;

public class ReverseArray14 {
    public static void main(String[] args) {
      int[] arr = {5, 6, 7, 8, 9, 10};
      int i=0, j=arr.length-1;
      while(i<j){
         int temp = arr[i];
         arr[i] = arr[j];
         arr[j] = temp;
          i++;
          j--;
      }
      for(int ele : arr)   System.out.print(ele+" ");

//        //another method
//        for(int i = 0; i < arr.length/2; i++){
//              int  temp = arr[i];
//              arr[i] = arr[(arr.length-1)-i];
//              arr[(arr.length-1)-i] = temp;
//        }
//        for(int ele : arr)   System.out.print(ele+" ");


    }
}
