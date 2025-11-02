package ExceptionHandling;

public class Basic {

    public static void main(String[] args) {
        int a=5, b=0;

        try {
            //int c = a / b;
            divide(a,b);
        }
        catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println("Normal Exception");
        }
        finally {
            System.out.println("this will always run");
        }
    }
    static int divide(int a, int b) throws ArithmeticException{
       if(b==0){
           throw new ArithmeticException("Please do not divide by zero");
       }else

        return a/b;
    }
}
