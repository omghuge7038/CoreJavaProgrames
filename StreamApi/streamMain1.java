package StreamApi;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class streamMain1 {
    public static void main(String[] args) {

        //create a list and filter all even numbers from list
        List<Integer> list1 = List.of(2,3,4,50,21,22,67);
       // System.out.println(list1);

   Stream<Integer> stream= list1.stream();
   List<Integer> newlist = stream.filter(i-> i%2==0).collect(Collectors.toList());
        System.out.println(newlist);

      List<Integer> newlist1=   list1.stream().filter(i->i>10).collect(Collectors.toList());
        System.out.println(newlist1);
    }


}
