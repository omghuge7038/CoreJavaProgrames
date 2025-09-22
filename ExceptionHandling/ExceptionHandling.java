package ExceptionHandling;

public class ExceptionHandling {
    public static void maim(String[]args){
        System.out.println("thise statement will be executed");
        try {
            Integer i = new Integer("abc");
        }
        catch (Exception e)
        {
            System.out.println("Exception caugh");

        }
        System.out.println("Thise statement will also be executed ");
    }
}
