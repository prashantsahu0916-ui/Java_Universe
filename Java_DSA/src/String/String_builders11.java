package String;

public class String_builders11 {
    public static void main(String[] args) {
        StringBuilder s =new StringBuilder("nandini");
          System.out.println(s);
          s.append("nandini"); // isme isi me add hoga new string nahi banegi jab ki string me new string ban jati thi + se add karne me isme ye funtion se add karte hai
          System.out.println(s.length() + " "+ s.capacity());
          // initial capacity 16 hoti hai
        StringBuilder s2 = new  StringBuilder(20); // capacity bhi daal sakte hai

        s.setCharAt( 2,'A'); //2nd index me char change ho jayega ye esa string me nahi hota
        // usi me hua dusra nahi bana string me dusra banta hai
        System.out.println(s);




        // string me value deni ho to
        String t  = s.toString();
        System.out.println(t);

    }
}
