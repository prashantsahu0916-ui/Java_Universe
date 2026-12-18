package Opps_02.first11;

public class ArrayReturn11 {
    public double [] calculator(int [] brr){
        int sum = 0;
        for(int x:brr){
            sum+=x;
        }
        double ave = (double) sum/brr.length;
        double [] arr = new double[2];
        arr[0]=sum;
        arr[1] = ave;
        return arr;

    }

}
