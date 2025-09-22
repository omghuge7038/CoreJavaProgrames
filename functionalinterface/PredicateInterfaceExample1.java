package functionalinterface;

import java.util.function.Predicate;

public class PredicateInterfaceExample1 {
    public static void main(String[] args) {
        Predicate<Integer>  lesserThan = i-> (i<18);
        System.out.println(lesserThan.test(15));

    }
}
