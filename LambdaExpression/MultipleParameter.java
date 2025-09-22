package LambdaExpression;

public interface MultipleParameter {
    int operation (int a,int b);

} class test{
    public static void main(String[] args) {
        MultipleParameter add = ((a, b) -> a+b);
        MultipleParameter multiply = ((a, b) -> a*b);

        System.out.println(add.operation(6,3));
        System.out.println(multiply.operation(4,5));
    }
}
