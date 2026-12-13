public class SumAverage49 {
    public static void main ( String[] args ) {
        System.out.println ("welcome to 2D sum of Array" );
        int[][] numArr = ArrayUtility.input2DArray ();

        long Sum = sum ( numArr );
        double avg = Average ( numArr );

        System.out.println ("sum of these Array:" + Sum);
        System.out.println ("avg of these Array:" + avg );
    }
    public static long sum(int[][] numArr){
        long sum=0;
        for ( int i = 0; i < numArr.length; i++ ) {
            for ( int j=0; j<numArr[i].length; j++ ) {
                sum += numArr[i][j];
            }
        }
        return sum;
    }
    public static double Average(int[][] numArr){
        if ( numArr.length ==0 )
            return 0;
        int rows = numArr.length;
        int cols = numArr[0].length;
      double size = rows*cols;
        return sum ( numArr )/size;
    }
}
