package PracticePrograms;

public class Swap {
    public static void main(String[] args) {
        int a=10;
        int b= 30;
        System.out.println("a = " +a + " b = " + b);

        a=a+b;//40
        b=a-b;   //10
        a=a-b;   //30

        System.out.println("a = "+ a + " b = "+ b);


    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
