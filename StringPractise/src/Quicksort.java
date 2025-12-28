public class Quicksort {
    public static void main(String[] args) {
        int[] arr={23,55,44,4,2,1,6,7,3};
        quicksorts(arr,0,arr.length-1);
        System.out.println("Values after sorting");
        for(int a:arr){
            System.out.print(a+" ");
        }

    }

    private static void quicksorts(int[] arr, int low, int high) {
        if(low<high) {
            int pivot = partition(arr, low, high);
            quicksorts(arr, low, pivot - 1);
            quicksorts(arr, pivot + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int i=low-1;
        int pivot=arr[high];
        for(int j=low;j<high;j++){
            if(arr[j]<pivot){
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        int temp=arr[i+1];
        arr[i+1]=arr[high];
        arr[high]=temp;
        return i+1;
    }
}
