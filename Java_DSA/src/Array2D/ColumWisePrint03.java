package Array2D;

public class ColumWisePrint03 {

    public static void main(String []args){
        int arr[][] = {{1,2,3} , {1,2,4},{5,3,7},{1,2,3}};
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr[i].length;j++){    this will not run because index bound error will comes
//                    reson second loops run more time analyis by dry run
//                System.out.print(arr[j][i]+" ");
//            }
//        }
           for(int j=0;j<arr[0].length;j++){
               for(int i=0;i<arr.length;i++){
                  System.out.print(arr[i][j]+" ");
              }
               System.out.println();
          }
    }

}
