package ExceptionHandling;

public class ArithmaticException extends Throwable {
    public static void main(String[]args){
        System.out.println("Thise statement will bw executed");

      try {
          int i=1000/0;
      }
       catch (Exception e)
       {
           System.out.println("Exception caugh");
       }
           System.out.println("Thise statement will not be executrd");
    }


}
