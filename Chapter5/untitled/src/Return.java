import java.nio.file.LinkPermission;
import java.util.Scanner;

public class Return {
    public static void main (String[] args) {

        int first= Read ()+1;
        int second =Read ()+1;

        int sum=++first+second;
        System.out.println (sum);
    }
    public static int Read(){
        Scanner input = new Scanner(System.in);
        System.out.print("Pls enter your first No:");
        int firstValue = input.nextInt ();
        return  firstValue;
    }
}
