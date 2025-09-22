package ExceptionHandling;

public class Geeks {
    public static void main(String[]args){
        try {
            int result= 20/0;
            String s= null;
            System.out.println(s.length());
        }
        catch (ArithmeticException e ) {
            System.out.println(e);
        }
         catch (NullPointerException e){
            System.out.println(e);
        }
    }
}
