package LambdaExpression;

import java.lang.FunctionalInterface;

@FunctionalInterface
public interface ZeroParameter {
    void display();

}
class Geeks {
    public static void main(String[]args)
    {
        ZeroParameter zeroParameterlambda = () -> System.out.println("THISE IS ZERO PARAMETER LAMBDA EXPRESSION");
        zeroParameterlambda.display();
    }
}
