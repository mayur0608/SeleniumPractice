package ExceptionHandling;

public class StringManipulation {

    public static void main(String[] args) {
        String str= "My name is mayur";
        getLastSecond(str);
    }

    public static void getLastSecond(String str){

        String[] sArray= str.split(" ");
        for(String w:sArray){
            System.out.println(w.charAt(w.length()-2));
        }

    }
}
