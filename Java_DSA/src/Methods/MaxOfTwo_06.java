package Methods;

public class MaxOfTwo_06 {
    public static int max(int a , int b, int c){
        if(a>=b && a>=c) return a;
        else if(b>=a && b>=c) return b;         //else statement likhana is mendetory becouse without else in some
        else return c;                          //condition return are not hit but return hit is compulsory in
    }                                           // return type
                                                // without else we give extra retun type 1.56
    public static void main (String[] args) {

        System.out.println(max(1,2 ,3));
    }
}
