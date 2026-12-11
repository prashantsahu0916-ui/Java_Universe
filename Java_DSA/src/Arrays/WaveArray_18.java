
package Arrays;

public class WaveArray_18 {

    public static void main(String[] args) {
      int[] arr = {1,2,3,4,5,6};    //array is shorted
      int n = arr.length;
      for(int j=0;j<n;j+=2){
          if(j==n-1) break; //for last index  for odd array    //iske siba ham j<n-1 bhi kar sakte hai
          int temp = arr[j];
          arr[j] = arr[j+1];
          arr[j+1] = temp;
      }
      for(int ele:arr){
          System.out.print(ele+" ");
      }
    }
}
