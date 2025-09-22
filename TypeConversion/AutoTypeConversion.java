package TypeConversion;

public class AutoTypeConversion {
    int x = 20;
    double y = 40.5;
    long p = 30;
    float q = 10.60f;
    void  sum(){
        double z = x + y;
        System.out.println("Sum of two numbers: " +z);
    }
    void  sub()
    {
        float r = p-q;
        System.out.println("Substraction of two numbers: " +r);
    }
    public static void main(String[]args){
        AutoTypeConversion autoTypeConversion = new AutoTypeConversion();
        autoTypeConversion.sum();
        autoTypeConversion.sub();
    }
}
