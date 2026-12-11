package Basic_Chije;

public class CharDataType {
    public static void main(String[] args) {
        char prashant = 'a';
        System.out.println(prashant);

//        typecasting - ek data type se doosra date type conversion
        char ch = 'A';
        int x = ch; // implicit typecasting
        System.out.println(x);

        char p = 'a';
        int  y = (int)p; // explicit typecasting
        System.out.println(y);

        char t = 'a';
        System.out.println(t+0); // bcz int + int = int also we do  t*1

        //integer to character
        int s = 39;
        char h = (char)s;
        System.out.println(h);



    }
}


//ascii values
//a = 97
//A = 65
//1 = 49 0=48

