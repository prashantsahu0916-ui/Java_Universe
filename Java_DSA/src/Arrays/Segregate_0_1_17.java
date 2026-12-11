package Arrays;

public class Segregate_0_1_17 {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 0, 1, 0, 0, 0, 1, 1, 1, 0 ,1,0 ,1 ,0};
        int n = arr.length - 1;
        int i = 0, j = n;
        while (i < j) {
            if (arr[i] == 0) i++;
            else if (arr[j] == 1) j--;
            else if (arr[i] == 1 && arr[j] == 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++; j--;
            }

        }
        for(int element : arr){
            System.out.print(element + " ");
        }
    }
    }
