package Array2D;

public class TransposeOfMatrix06 {
    public static void main(String[] args) { //only square matrix
        int arr[][] = {{1, 2, 3}, {1, 2, 4}, {5, 3, 7}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<i;j++){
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
