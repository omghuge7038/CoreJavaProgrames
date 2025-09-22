package String;

public class Basics {
    public static void main(String[]args){
        String s1 = "Hello";
        String s2 = new String("World");
        System.out.println(s1);
        System.out.println("Length :"+ s1.length());
        System.out.println(s1.equalsIgnoreCase("hello"));
        String s3 = s1.concat(" "+ s2);

    }
}
