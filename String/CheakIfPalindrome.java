package String;

public class CheakIfPalindrome {
    public static void main(String[] args) {
        String str = "madam";
        String reversed = new StringBuilder(str).reverse().toString();
        if (str.equals(reversed)){
            System.out.println("Pallindrome");
            

        }else {
            System.out.println("Not Pallindrome");
        }
    }
}
