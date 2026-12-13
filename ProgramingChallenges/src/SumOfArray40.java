public class SumOfArray40 {
    public static void main ( String[] args ) {
        System.out.println ("Welcome to array sum and average" );
         int[] numArray = ArrayUtility.inputArray ();
         long sum = sum(numArray);
         double avg = average ( numArray );
        System.out.println ("sum of the number is :"+sum );
        System.out.println ("average of number is :"+avg );
    }
    public static long sum(int[] numArray){
        long sum=0;
        for(int i=0; i<numArray.length; i++){
            sum +=numArray[i];
        }
        return sum;
    }
    public static  double average(int[] numArray){
        long sum = sum ( numArray );
        return (sum/numArray.length);
    }
}
