package Java8;
interface  Myinterface{
    void sayHellow();
}

public class LambdaExample {
    public static void main(String[] args) {
        Myinterface greeting = ()->
                System.out.println("Hello from lambda ");
        greeting.sayHellow();
    }
}
