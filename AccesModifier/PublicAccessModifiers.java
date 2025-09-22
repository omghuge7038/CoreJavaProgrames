package AccesModifier;

public class PublicAccessModifiers {
    public String fname = "Virat";
    public String lname = "Kohli";
    public String email = "Virat@kohli";
    public int age = 35;

}
class Second {
    public static void main(String[]args){
    PublicAccessModifiers obj = new PublicAccessModifiers();
    System.out.println("Name: "+ obj.fname +" "+ obj.lname);
    System.out.println("Email:"+ obj.email);
        System.out.println("Age:"+ obj.age);
    }
}