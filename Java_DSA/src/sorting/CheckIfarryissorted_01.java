package sorting;

public class CheckIfarryissorted_01 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 7, 9};
        for (int i = 0; i <= arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                System.out.println("Array is not sorted");
                break;
            } else System.out.println("arry is sorted");
        }
    }
}
//funtion bana kar return le sakte hai gfg
