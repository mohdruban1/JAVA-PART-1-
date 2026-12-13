public class Two_D_Array7 {
    public static void main ( String[] args ) {
//    int[][] arr = new int[2][3];
        int[][] arr1 = { { 1, 2, 3, 2 }, { 8, 9, 4 } };

        for ( int i = 0; i < arr1.length; i++ ) {
            for ( int j = 0; j < arr1[ i ].length; j++ ) {
                System.out.print ( arr1[ i ][ j ] + " " );
            }
            System.out.println ( );
        }
    }
}
