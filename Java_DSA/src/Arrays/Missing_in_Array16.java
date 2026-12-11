package Arrays;

import java.util.Scanner;
//  isme error hai baad me check karna kaha dikkat hai
public class Missing_in_Array16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr = {1,2,3,5,6,7,8,9};
      System.out.print("The missing element of the array is: "+printMissing(arr));
    }
    public static int printMissing(int[] arr){
        int n = arr.length; //total number of element in arry is n+1
       int sum = (n+1)*(n+2)/2;                                      //  n*(n+d)/2
        int arrSum=0;
        for(int ele : arr){
            arrSum = arrSum + ele;
        }
        int missing = sum-arrSum;
        return missing;
    }
}
