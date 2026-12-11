package String;

public class PassingStringToMethod03 {
    public static void change(String x){
        x = "Utkarsh";
    }
    public static void main(String[] args) {
        String x = "raghav";
        System.out.println(x);
        change(x);
        System.out.println(x);
    }
}
//it is pass by value not pass by referance