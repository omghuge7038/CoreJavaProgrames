package PracticePrograms;

public class Animal4 {
    void eat(String name){
        System.out.println(name + "Im Eating");
    }
    void run(String name){
        System.out.println("Im Running");
    }

    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.eat();
        animal.run();
    }
}