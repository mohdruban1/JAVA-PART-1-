import java.util.Scanner;

public class Pattern {
    public static void main(String[] args) {
        int prev1Value=1;
        int prev2Value=1;
        int NewValue=1;
        for (int i=1; i<=5; i++){
            for (int j=1; j<=i; j++){
                System.out.print(NewValue+",");
                NewValue=prev1Value+prev2Value;
                prev1Value=prev2Value;

                prev2Value=NewValue;

            }
            System.out.println();
        }
    }
}
