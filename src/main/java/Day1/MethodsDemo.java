package Day1;

public class MethodsDemo {

    public static void main(String[] args) {

        MethodsDemo m= new MethodsDemo();
       String name= m.getData();

        System.out.println(name);

        OOPS o = new OOPS();
        o.getData();
    }

    public String getData(){
        System.out.println("hello world");
        return "Mayur baghla";
        //System.out.println("A");
    }
}
