package array;

public class ZerosAtEnd {
    public static void main(String[] args) {
        int[] arr={1,3,0,5,8,0,6,0};
        int j=-1;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==0){
                j=i;
                break;
            }
        }
        if(j==-1){
            System.out.println("No Zeros found in this array");
        }
        for(int i=j+1;i<arr.length;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }
        System.out.println("After");
        for(int a:arr){
            System.out.print(a+" ");
        }
    }
}
