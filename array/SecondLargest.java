package array;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr={3,2,1,5,7,7,1,6};
        int largest=arr[0];
        int secondlar=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>largest){
                secondlar=largest;
                largest=arr[i];
            }
            else if(arr[i]<largest&&arr[i]>secondlar){
                secondlar=arr[i];
            }
        }
        System.out.println("Largest : "+largest+" Second Largest : "+secondlar);
    }
}
