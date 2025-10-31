public class H_Pattern {
    public static void main(String[] args) {
        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                if (j==0 || j == 5-1 || i == (5-1)/2 ) {
                    System.err.print("*");
                }else{
                    System.err.print(" ");
                }
            }
            System.err.println();
        }
    }
}
