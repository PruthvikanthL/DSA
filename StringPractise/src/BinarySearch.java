public class BinarySearch {
    public static void main(String[] args) {
        int[] testArr={2,6,7,8,10,11,23};
        int left=0;
        int right=testArr.length-1;
        int tar=44;
        while(left<=right){

            int mid=(left+right)/2;
            if(testArr[mid]==tar){
                System.out.println("The searching element found at "+mid);
                return;
            }
            else if(testArr[mid]<tar){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        System.out.println("Element not found");
    }
}
