package array;

public class LeftRotatebyOne {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        int[] arr2={1,2,3,4,5,6,7};
        int n=arr.length;
        int temp=arr[0];
        for(int i=1;i<n;i++){
            arr[i-1]=arr[i];
        }
        arr[n-1]=temp;
        for(int a:arr){
            System.out.print(a+" ");
        }

    }

}
