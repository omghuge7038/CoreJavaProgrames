package Revision;

import java.util.Scanner;

public class StrongCheak {
    public static int Factorial(int d){
        int f= 1;
        for (int i=1; i<=d; i++){
            f*= i;

        }
        return f;
    }
public static boolean Isstrong(int n){
        int temp = n;
        int sum = 0;

        while (temp>0){
            int digit = temp%10 ;
            sum+= Factorial(digit);
            temp/= 10;

        }
        return  sum==n;
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();

        if (Isstrong(num)){
            System.out.println(num+ " is a strong numer");

        }else {
            System.out.println(num+ " is not a strong number");
        }

    }
}
