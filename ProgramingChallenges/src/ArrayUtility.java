import java.util.Scanner;

public class ArrayUtility {
    public static int[] inputArray ( ) {
        Scanner input = new Scanner ( System.in );
        System.out.print ( "pls enter the Size:" );
        int Size = input.nextInt ( );
        int[] nums = new int[ Size ];
        System.out.println ( "Pls enter the array:" );
        for ( int i = 0; i < Size; i++ ) {
            System.out.print ( "Pls the value index " + i + " is:" );
            nums[ i ] = input.nextInt ( );
        }
        return nums;
    }

    public static void displayArray ( int[] numArray ) {
        for ( int i = 0; i < numArray.length; i++ ) {
            System.out.print ( numArray[ i ] + " " );
        }
        System.out.println ( );
    }

    public static int[][] input2DArray ( ) {
        Scanner input = new Scanner ( System.in );

        System.out.print ( "pls enter the row Size:" );
        int rowSize = input.nextInt ( );

        System.out.print ( "pls enter the colomn Size:" );
        int columnSize = input.nextInt ( );

        int[][] numArray =new int[rowSize][columnSize];

        System.out.println ( "Pls enter the array:" );
        for ( int i = 0; i < rowSize; i++ ) {
            for ( int j=0; j<columnSize; j++ ) {
                System.out.print ( "Pls the enter rows " + (i+1) + " colomn is " + (j+1) + "=" );
                numArray[i][j] = input.nextInt ();
            }
        }
        return numArray;
    }
}
