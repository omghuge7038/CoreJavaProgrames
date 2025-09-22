package Revision;

import java.util.Scanner;

public class MinMax {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Scanner sc = new Scanner(System.in);
        int max= Integer.MIN_VALUE, min= Integer.MAX_VALUE;
        char ch;
        do {
            System.out.println("Enter a number");
            int num=sc.nextInt();
            if (num > max) max=num;
            if (num< min ) min=num;
            System.out.println("Contineu ?(y/n");
            ch = in.next().charAt(0);



        }while (ch=='y' || ch=='Y');
        System.out.println("Max = "+max + " Min = " +min);
    }
}
