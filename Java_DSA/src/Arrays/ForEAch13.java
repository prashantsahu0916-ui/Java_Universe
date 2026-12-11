package Arrays;

public class ForEAch13 {
    public static void main(String[] args) {
        int[] arr = {5, 6, 7, 8, 9, 10};
        for (int element : arr) {
            System.out.print(element+" ");     //only use display the element of the arry
        }
        System.out.println();
        for(int element : arr){
            element  = element + 1; //arry ke element ki copy banti hai to yaha se arry me koi change nahi hoga
            System.out.print(element+" ");
        }
        for(int element : arr){
            System.out.print(element+" ");
        }
    }

}
