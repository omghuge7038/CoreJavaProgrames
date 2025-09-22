package Revision;

public class DivBy9 {
    public static void main(String[] args) {
        int sum=0;
        int count=0;
        System.out.println("Divisible by 9 Between 100 and 200");
        for (int i=100; i<=200; i++){
            if (i%9==0){
                System.out.print(i   + " ");
                sum+= i;
                count++ ;

            }
        }
        System.out.println("\nCount = " +count + " Sum = " + sum);
    }
}
