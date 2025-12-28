public class BinarySearchTer {
    public static void main(String[] args) {
        int[] testArr=new int[1000];
        int left=0;
        int right=testArr.length-1;
        int tar=44,mid=0;
        while(left<=right){
            mid=(left+right)/2;
            if(testArr[mid]==tar){
                System.out.println("Element found at "+mid);
            }
            else if(testArr[mid]>tar){
                left=mid+1;
            }
            else{
                right=mid-1;
            }

        }

        System.out.println("Element not found");
    }
}
