package functionalinterface;

import java.util.function.Predicate;

public class PredicateInterfaceExample2 {
    public static void main(String[] args) {
        Predicate<Integer> greterthanTen = (i)-> i>10;

        Predicate<Integer> lowerThanTwenty = (i)-> i<20;
        boolean result=
                greterthanTen.and(lowerThanTwenty).test(15);
        System.out.println(result);

        boolean result2=
                greterthanTen.and(lowerThanTwenty).negate().test(15);
        System.out.println(result2);
    }
}
