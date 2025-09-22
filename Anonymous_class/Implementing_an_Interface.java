package Anonymous_class;

interface Greeting {
    void sayHello();
}

public class Implementing_an_Interface {
    public static void main(String[] args) {
        Greeting greeting = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello from anonymous class!");
            }
        };

        greeting.sayHello();
    }
}

