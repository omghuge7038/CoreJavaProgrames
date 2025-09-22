package Revision;

import java.util.Scanner;

public class ReverseMultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        System.out.println("Revesre multiplication table of "+num +" : ");
        for (int i = 10; i>=1; i--){
            System.out.println(num + " * "+ i + " = "+(num*i));
        }
    }
}
