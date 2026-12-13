public class maxandmin42 {
    public static void main ( String[] args ) {
        int[] myArr= ArrayUtility.inputArray ();
        int max = max(myArr);
        int min = min(myArr);
        System.out.println ("max number is "+ max );
        System.out.println ("min number is "+ min );
    }
    public static int max ( int[] myArr){
        if(myArr.length == 0) {
            return  Integer.MIN_VALUE;
        }
        int max = myArr[0];
        for ( int i=0; i<myArr.length; i++ ){
            if(max<myArr[i]){
                max=myArr[i];
            }
        }
        return max;
    }
    public static int min(int[] myArr){
        if(myArr.length == 0) {
            return  Integer.MAX_VALUE;
        }
        int min = myArr[0];
        for ( int i=0; i<myArr.length; i++ ){
            if(min>myArr[i]){
                min=myArr[i];
            }
        }
        return min;
    }
}
