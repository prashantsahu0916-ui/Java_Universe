package Array2D;

// Mentor analysis: Square matrix ka transpose in-place kiya gaya hai — diagonal ke ek side wale elements swap karke.

public class TransposeOfMatrix06 {
    public static void main(String[] args) { //only square matrix
        int arr[][] = {{1, 2, 3}, {1, 2, 4}, {5, 3, 7}};
        for(int i=0;i<arr.length;i++){
            // Sirf diagonal ke neeche wale hisse par swap karo, warna double swap ho jayega.
            for(int j=0;j<i;j++){
                // Swap ke liye temp me value bachayi.
                int temp =  arr[i][j];          //double bar swap ho jate hai fir se besa ban jata hai isliye
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;

            }

        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    }
}

/*
 * IMPORTANT CONCEPTS
 * 1. Transpose me arr[i][j] aur arr[j][i] ki jagah badal jati hai.
 * 2. j < i rakhna zaruri hai; poora loop chalaya to har pair do baar swap hokar matrix wapas original ban jayega.
 * 3. Ye in-place method sirf square matrix ke liye hai.
 * 4. Time Complexity: O(n^2). Extra Space: O(1).
 *
 * INTERVIEW QUESTIONS AND ANSWERS
 * Q1. How do you transpose a square matrix in place?
 * Ans. I swap arr[i][j] with arr[j][i] for elements on one side of the main diagonal.
 *
 * Q2. Why is the inner loop limited to j less than i?
 * Ans. To avoid swapping the same pair twice, which would restore the original matrix.
 *
 * Q3. Can this be done for rectangular matrices in place?
 * Ans. No, rectangular transpose needs a new matrix because dimensions change.
 *
 * Q4. What is the complexity?
 * Ans. Time is O(n squared) and extra space is O(1).
 */
