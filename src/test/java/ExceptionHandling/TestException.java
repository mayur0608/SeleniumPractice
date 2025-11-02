package ExceptionHandling;

public class TestException {

    public static void main(String[] args) {

            int a = 1, b = 0;
        try {  int c = a / b;
        } catch (ArithmeticException e) {
            try {
                throw new MyOwnException("This is a custom exception",e);


            } catch (MyOwnException ex) {
                System.out.println("Caught this new custom exception : " + ex.getMessage());
                System.out.println("The cause of the exception is: "+ ex.getCause());
            }

        }
    }
}
