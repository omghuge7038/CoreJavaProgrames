package StreamApi;
//Remove Duplicates From the string and return in same order
public class RemoveDuplicates {
    public static void main(String[] args) {
       String s = "dabcadefg";
       s.chars().distinct().mapToObj(x->(char)x).forEach(System.out::print);
    }
}
