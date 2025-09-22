package PracticePrograms;

public class StaticAndNonStaticMethods {
    public static void StaticMethod(){
        System.out.println("Thise is a static method");
    }
    public void nonStaticMethod(){
        System.out.println("Thise is a non static method:");
    }

    public static void main(String[] args) {
        StaticAndNonStaticMethods.StaticMethod();
        StaticAndNonStaticMethods obj = new StaticAndNonStaticMethods();
        obj.nonStaticMethod();
    }
}
