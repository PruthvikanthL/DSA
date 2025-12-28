public class MergeSort {
    public static void main(String[] args) {
        int[] arr={5,3,12,7,1,2};
        System.out.println("Values before sorting");
        for(int a:arr){
            System.out.print(a+" ");
        }
        mergeSort(arr,0,arr.length-1);
        System.out.println("Values after sorting");
        for(int a:arr){
            System.out.print(a+" ");
        }
    }

    private static void mergeSort(int[] arr, int left, int right) {
        if(left<right){
            int median=(left+right)/2;
            mergeSort(arr,left,median);
            mergeSort(arr,median+1,right);
            merge(arr,left,median,right);
        }
    }
    public static void merge(int[] arr,int left,int median,int right){
        int n1=median-left+1;
        int n2=right-median;
        int[] larr=new int[n1];
        int[] rarr=new int[n2];

        for(int x=0;x<n1;x++){
            larr[x]=arr[left+x];
        }
        for(int x=0;x<n2;x++){
            rarr[x]=arr[median+1+x];
        }
        int i=0;
        int j=0;
        int k=left;
        while(i<n1&&j<n2){
            if(larr[i]<=rarr[j]){
                arr[k]=larr[i];
                i++;
            }
            else{
                arr[k]=rarr[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            arr[k]=larr[i];
            i++;
            k++;
        }
        while(j<n2){
            arr[k]=rarr[j];
            j++;
            k++;
        }
    }
}
