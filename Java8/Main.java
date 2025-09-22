package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        Predicate<String> startWithLetterV = x ->x.toLowerCase().charAt(0) =='v';
        Predicate<String> endWithLetterL = x-> x.toLowerCase().charAt(x.length()-1)=='L'; ;
Predicate<String> and = startWithLetterV.or(endWithLetterL);
        System.out.println(and.test("Vipul"));

    }

};



