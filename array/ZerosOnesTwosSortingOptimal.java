package array;

public class ZerosOnesTwosSortingOptimal {
    public static void main(String[] args) {
        int[] arr={0,0,0,1,0,1,0,1,2,1,0,1,1,0,2};
        //here it flows Dutch national flag rule here its time complexity is O(N)
        int low=0,mid=0,high=arr.length-1;
        while(mid<high){
            if(arr[mid]==0){
                int temp=arr[low];
                arr[low]=arr[mid];
                arr[mid]=temp;
                low++;
                mid++;
            }
            else if(arr[mid]==1){
                mid++;
            }
            else{
                int temp=arr[mid];
                arr[mid]=arr[high];
                arr[high]=temp;
                high--;
            }
        }
        for(int a:arr){
            System.out.print(a+" ");
        }
    }
}
