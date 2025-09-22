package PracticePrograms;

import java.util.*;
import java.util.stream.Collectors;

public class StreamIntermediateOperationsExample {
    public static void main(String[] args) {
        List<List<String>> listofList = Arrays.asList(
                Arrays.asList("Reflection", "Collection" , "Stream"),
                Arrays.asList("Structure ", "State" ,"Flow"),
                Arrays.asList("Sorting" , "Mapping" , "Reduction" , "Steam")

        );
        // Create a set to hold intermediate results
        Set<String>  intremediateResult = new HashSet<>();

        // Stream pipeline demonstrating various intermediate operations
 List<String> result = listofList.stream()
         .flatMap(List :: stream)                        //flatten the list of list into a single stream

         .filter(s -> s.startsWith(s))                                     //Filter element start with s

         .map(String::toUpperCase)                       //Transform each element to uppercase
         .distinct()                                     //Remove Duplicates
         .sorted()                                       //Sorted element
         .peek(s -> intremediateResult.add(s))     // perform an action Add
         .collect(Collectors.toList());                  // Collect the final result into a list

        System.out.println("InterMediate Results");
        intremediateResult.forEach(System.out::println);
        System.out.println("Final Result");
        result.forEach(System.out::println);


    }
}
