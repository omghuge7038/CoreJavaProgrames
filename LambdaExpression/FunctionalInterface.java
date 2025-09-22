package LambdaExpression;
// Java program to demonstrate lambda expressions
// to implement a user defined functional interface.

// A sample functional interface (An interface with
// single abstract method

public interface FunctionalInterface {

    // An abstract function
    void abstractFun(int x);

    // A non-abstract (or default) function
default void normalFunc(){
    System.out.println("Hello");
}
}
class Test{
    public static void main(String[] args) {
       FunctionalInterface fobj = (int x)-> System.out.println(2*x);
       fobj.abstractFun(5);
    }
}
