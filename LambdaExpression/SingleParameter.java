package LambdaExpression;

import java.util.ArrayList;

class SingleParameter {
    public static void main(String[]args){
        ArrayList<Integer> a1 = new ArrayList<Integer>();
        a1.add(1);
        a1.add(2);
        a1.add(3);
        a1.add(4);

        // Using lambda expression to print all elements of al
        System.out.println("Elements of the ArrayList: ");
        a1.forEach(n-> System.out.println(n));

        // Using lambda expression to print even elements
        System.out.println("Even elements from ArrayList: ");
        a1.forEach(n->{
            if (n%2==0)
                System.out.println(n);
        });
    }

}
