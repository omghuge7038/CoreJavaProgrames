package Revision;

interface A{
    default void hello(){
        System.out.println(" Hello from A ");
    }
}
interface B extends A {
    default void hello() {
        System.out.println(" Hello from B ");
    }
}
interface C extends A {
    default void hello() {
        System.out.println(" Hello from C ");
    }
}
class D implements B,C{
    @Override
    public void hello() {
        B.super.hello();

        
        System.out.println("Hello from D");
    }
}
public class DiamondProblem {
    public static void main(String[] args) {
        D object = new D();
        object.hello();

    }
}