package Opps_02.o13;

public abstract
class  Language {
    public abstract  void greet();
}
 class Hindi extends Language{
    public void greet(){
    System.out.println("Suprabhat !");
    }
}
 class English extends Language {
    public void greet() {
        System.out.println("GoodMorning !");
    }
}
class Frech extends Language {
    public void greet() {
        System.out.println("Bonjour !");
    }
}
class UseLanguage {
    public static void main(String[] args) {
        Language l;
        l = new Hindi();
        l.greet();

        l = new English();
        l.greet();


        l = new Frech();
        l.greet();
    }
}
