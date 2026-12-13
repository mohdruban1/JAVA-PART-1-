import java.util.Scanner;
public class main{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter your name:");
        String name= input.nextLine();
        System.out.println("GoodMorning" + name);

        System.out.println(name + "Also tell me yor self");
        int age=23;
        System.out.println("your age is " + age);
    }
}