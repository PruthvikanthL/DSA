public class BubbleSort {
    public static void main(String[] args) {
        int[] arr={4,2,3,7,1,3};
        int size=arr.length;
        int temp=0;
        System.out.println("Values before sorting");
        for(int a:arr){
            System.out.print(a+" ");
        }
        System.out.println();
        for(int i=0;i<size;i++){
            for(int j=0;j<size-i-1;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
            for(int a:arr){
                System.out.print(a+" ");
            }
            System.out.println();
        }
        System.out.println("Values after sorting is");
        for(int a:arr){
            System.out.print(a+" ");
        }
    }
}
