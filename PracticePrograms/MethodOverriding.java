package PracticePrograms;
class Superclass{
    void MethodofSuperClass(){
        System.out.println("Method of Superclass");
    }
}
class Subclass extends Superclass{
    void MethoofSuperClass(){
        System.out.println("Method of Subclass");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Superclass superclass = new Superclass();
        superclass.MethodofSuperClass();
        Subclass subclass = new Subclass();
        subclass.MethoofSuperClass();
    }

}
