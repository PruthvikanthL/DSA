public class SelectionSort {
    public static void main(String[] args) {
        int[] arr={5,1,7,3,2};
        int size=arr.length;
        int temp=0;
        System.out.println("Values before swapping");
        for(int a:arr){
            System.out.print(a+" ");

        }
        System.out.println();
        for(int i=0;i<size-1;i++){
            int minIndex=i;
            for(int j=i+1;j<size;j++){
                if(arr[minIndex]>arr[j]){
                    minIndex=j;
                }
            }
            temp=arr[minIndex];
            arr[minIndex]=arr[i];
            arr[i]=temp;
        }
        System.out.println("Values after swapping");
        for(int a:arr){
            System.out.print(a+" ");
        }
    }
}
