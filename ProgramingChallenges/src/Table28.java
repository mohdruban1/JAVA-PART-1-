import java.util.Scanner;

public class Table28 {
    public static void main (String[] args) {
        System.out.println ("Welcome to table");
        clac (Value ());
    }

//    Pls Enter the Find table value
    public static int Value(){
        Scanner input = new Scanner ( System.in );
        System.out.print ("Pls Enter the Find table value:");
        int num = input.nextInt ();
        return num;
    }
// calculate the table
    public static void clac(int num){
        for (int i=1; i<=10; i++){
        Display(num*i);
        }
    }
//    Display the table
  public static void Display(int val){
        System.out.println (val);
    }
}
