package Arrays;

public class Merge2SortedArrays21 {
    //Merge 2 Sorted Arrays in a single big array.
    public static void main(String[] args) {
        int[] a = {2,3,6,8,9};
        int[] b = {1,2,3,4,5,7};
        int[] c = new int[a.length+b.length];
        for(int ele: c) System.out.print(ele+" ");
        System.out.println();
        merge(a,b,c);
        for(int ele: c) System.out.print(ele+" ");
        System.out.println();


    }
    public static void merge(int[] a,int[] b,int[] c){
        int i=0, j=0, k=0;
        while(i<a.length && j<b.length){
            if(a[i]<=b[j]){
                c[k]=a[i];
                i++; k++; // also we can return as c[k++] = a[i++];
            }
            else if(a[i]>=b[j]){
                c[k]=b[j];
                j++; k++;
            }
        }
        while(i<a.length){
            c[k++]=a[i++];
        }
        while(j<b.length){
            c[k++]=b[j++];
        }
    }
}
