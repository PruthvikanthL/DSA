package array;

public class MissingValueByXOR {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,8,9,10};
        int n=arr.length+1;
        int xor1=0;
        int xor2=0;
        for(int i=1;i<n;i++){
            xor1=xor1^i;
        }
        for(int i=0;i<arr.length-1;i++){
            xor2=xor2^arr[i];
        }
        int missing=xor1^xor2;
        System.out.println("missing value :"+missing);
    }
}
