package Array2D;

public class For_EachLoop04 {
    public static void main(String[] args) {
        int arr[][] = {{1,2,3} , {1,2,4},{5,3,7},{1,2,3}};
        //1st method
//

        for(int[] a : arr){
            for(int ele: a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
