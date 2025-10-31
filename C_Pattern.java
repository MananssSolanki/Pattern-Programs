public class C_Pattern {
    public static void main(String[] args) {
        int n = 10;
        // for(int i = 0; i < n; i++){
        //     for(int j = 0; j < n; j++){
        //         if (i == 0 && j>0 || i==n-1 && j>0 || j==0 && i>0 && i<n-1) {
        //             System.err.print("*");
        //         }else{
        //             System.err.print(" ");
        //         }
        //     }
        //     System.err.println();
        // }

        for(int i = n; i > 0; i--){
            for(int j =0; j < n-i; j++){
                System.out.print(" ");
            }
            for(int k = 0; k< i; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
