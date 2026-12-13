public class OpositePyramid {
    public static void  main(String[] args){
        for (int i=1; i<=5;i=i+1){
            for (int k=i; k<5; k=k+1) {
                System.out.print("  ");
            }
            for (int j=1; j<=i; j=j+1){
                System.out.print("* ");
            }
            System.out.println(" ");
        }
    }
}
