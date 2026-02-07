package array;

public class Largest {
    public static void main(String[] args) {
        int[] arr={3,1,4,2,6,7};
        int largest=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.println("The larget element in array is "+largest);
    }
}
