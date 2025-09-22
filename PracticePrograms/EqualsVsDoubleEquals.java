package PracticePrograms;

public class EqualsVsDoubleEquals {
    public static void main(String[] args) {
        //Example with String
        String str1 = new String("Hellow");
        String str2 = new String("Hellow");

        System.out.println("str1 == str2: " + (str1 == str2));         // false — different objects
        System.out.println("str1.equals(str2): " + str1.equals(str2)); // true — same content

        //Example with Integer
        Integer num1 = Integer.valueOf(120);
        Integer num2 = Integer.valueOf(120);
        System.out.println("\nnum1 == num2: " + (num1 == num2));         // false — distinct Integer objects beyond cache
        System.out.println("num1.equals(num2): " + num1.equals(num2));  // true — same numerical value


    }
}
