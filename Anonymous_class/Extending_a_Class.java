package Anonymous_class;
class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

public class Extending_a_Class {
    public static void main(String[] args) {
        Animal dog = new Animal() {
            @Override
            void sound() {
                System.out.println("Dog barks");
            }
        };

        dog.sound();
    }
}
