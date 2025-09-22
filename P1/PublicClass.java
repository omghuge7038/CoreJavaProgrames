package P1;

public class PublicClass {
    public void greet(){
        System.out.println("Hello from public class");

    }

    public static void main(String[] args) {
        PublicClass publicClass = new PublicClass();
        publicClass.greet();
    }
}
