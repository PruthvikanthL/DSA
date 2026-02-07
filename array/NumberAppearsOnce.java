package array;

public class NumberAppearsOnce {
    public static void main(String[] args) {
        int[] arr={1,1,2,3,3,4,4};
        int xor1=0;
        for(int i=0;i<arr.length;i++){
            xor1=xor1^arr[i];
        }
        System.out.println("once appeared value is "+xor1);
    }
}
