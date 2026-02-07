package array;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr={1,1,2,2,2,3,3,3};
        int num=remove(arr);
        System.out.println();
        System.out.println("The Unique elements in array is "+num);

    }
    public static int remove(int[] arr){
        int i=0;
        for(int j=1;j<arr.length;j++){
            if(arr[i]!=arr[j]){

                i++;
            }
        }
        for(int k=0;k<i+1;k++){
            System.out.print(arr[k]+" ");
        }
        return i+1;
    }
}
