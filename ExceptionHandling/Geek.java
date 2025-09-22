package ExceptionHandling;

public class Geek {
    public static void main(String[]args){
        try {
            int res=10/0;
        }
        catch (Exception e){
            System.out.println("Exception Cough: "+e);
        }
    }
}
