package PracticePrograms;

public class Swapping {
    public static void main(String[] args) {
        String str1 = "java";
        String str2 = "programing";

        System.out.println("Before swap:");
        System.out.println("str1 = " + str1);
        System.out.println("str2 = " + str2);

        String temp = str1;
        str1 = str2;
        str2 = temp;

        System.out.println("\nAfter swap:");
        System.out.println("str1 = " + str1);
        System.out.println("str2 = " + str2);
    }
}
