package PracticePrograms;

public class Animal {
    void eat(){
        System.out.println("Im Eating");
    }
    void run(){
        System.out.println("Im Running");
    }

    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.eat();
        animal.run();
    }
}
