public class ZerooneTriangle {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                //for printing 1 and 0 Simultaneously first we need to draw like a matrix way they point out like (1,1), (2,1),(2,3)...
                // if that sum of i+j is even number then put 1 if odd number put 0 this Strategy its following 
                int sum=i+j;
                if(sum%2==0){
                    System.out.print("1 ");
                }
                else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
}
