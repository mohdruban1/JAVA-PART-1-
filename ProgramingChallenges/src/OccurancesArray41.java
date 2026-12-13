import java.util.Scanner;

public class OccurancesArray41 {
    public static void main ( String[] args ) {
        System.out.println ("Welcome to Array Occerances" );
        Scanner input = new Scanner ( System.in );

        int[] numArr = ArrayUtility.inputArray ();

        System.out.print ( " now enter the number want to find:" );
        int num = input.nextInt ( );

        int occurances= noofOccurance ( numArr,num );
        System.out.println ("your elemnt was found " + occurances +" times" );
    }
    public static int noofOccurance(int[] numArray, int num){
        int occ=0;
        for ( int i=0; i<numArray.length; i++ ){
            if ( numArray[i] == num)
                occ++;
        }
        return occ;
    }
}
