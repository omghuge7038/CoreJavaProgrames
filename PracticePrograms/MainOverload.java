package PracticePrograms;

public class MainOverload {
    public static void main(String[]args){
        System.out.println("Main method with string [] args");
        main();
        main(5);
        main("java");
    }
    public static void main(){
        System.out.println("Main with no arguments");
    }

    public static void main(int x) {
        System.out.println("Main with int :"+x);

    }
    public static void main(String name){
        System.out.println("Main with String : "+ name);
    }
}

