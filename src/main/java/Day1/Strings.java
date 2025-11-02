package Day1;

public class Strings {


    public static void main(String[] args) {
        String s = "My name is Mayur";

        String[] spllittedArray = s.split(" ");
        System.out.println(spllittedArray[0]);

        for (String a : spllittedArray) {
            System.out.println(a);
        }
        for (int i = 0; i < s.length(); i++) {
            System.out.println(s.charAt(i));
        }

    }
}


