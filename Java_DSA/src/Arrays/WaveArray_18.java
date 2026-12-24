
package Arrays;

// Mentor analysis: Sorted array ke adjacent pairs swap karke wave pattern banaya gaya hai.

public class WaveArray_18 {

    public static void main(String[] args) {
      int[] arr = {1,2,3,4,5,6};    //array is shorted
      int n = arr.length;
      // Har dusre index par pair swap hoga.
      for(int j=0;j<n;j+=2){
          // Odd length me last element akela reh jayega.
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

/*
 * IMPORTANT CONCEPTS
 * 1. Wave array me pattern up-down hota hai, jaise arr[0] >= arr[1] <= arr[2] >= arr[3].
 * 2. Sorted array me har pair swap karne se ye pattern ban jata hai: 2,1,4,3,6,5.
 * 3. Agar array sorted na ho to ye simple trick hamesha wave nahi degi.
 * 4. Time Complexity: O(n). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. What is a wave array?
 * Ans. A wave array follows an up-down pattern such as a0 greater than or equal to a1, a1 less than or equal to a2, and so on.
 *
 * Q2. How does swapping pairs help here?
 * Ans. In a sorted array, swapping adjacent pairs creates the required up-down pattern.
 *
 * Q3. What happens with odd length?
 * Ans. The last element remains unpaired and stays in place.
 *
 * Q4. What is the complexity?
 * Ans. Time is O(n) and extra space is O(1).
 */
