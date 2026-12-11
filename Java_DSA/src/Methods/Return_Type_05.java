package Methods;

public class Return_Type_05 {
    public static int prashun(){
        System.out.println("p");
        System.out.println("s");
        return 5;
    }
    public static void main (String[] args) {
        System.out.println(prashun());
        System.out.println(3+prashun());
        prashun(); //stand alone call lagayi bas
    }
}
