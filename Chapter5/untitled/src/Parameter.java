import java.util.Scanner;

public class Parameter {
    public static void main (String[] args) {
        System.out.println (SumToNumber ( Read (),Read () ));

    }
    public static int SumToNumber (int first , int second){
      int sum =first+second;
        return  sum;
    }
    public static int Read(){
        Scanner input = new Scanner(System.in);
        System.out.print("Pls enter your first No:");
        int Value = input.nextInt ();
        return Value;
    }
}
