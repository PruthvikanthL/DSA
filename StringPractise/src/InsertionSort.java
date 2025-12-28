public class InsertionSort {
    public static void main(String[] args) {
        int[] arr={3,1,5,6,2};
        int size=arr.length;
        int j,key;
        for(int i=1;i<size;i++){
            j=i-1;
            key=arr[i];
            while(j>=0&&arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        for(int a:arr){
            System.out.print(a+" ");
        }
    }
}
