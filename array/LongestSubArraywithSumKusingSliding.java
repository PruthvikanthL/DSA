package array;

public class LongestSubArraywithSumKusingSliding {
    public static void main(String[] args) {
        int[] arr={1,2,3,1,1,1,1,4,2,3};
        int k=3;
        int sum=0,maxLength=0,left=0;
        for(int right=0;right<arr.length;right++){
            sum=sum+arr[right];
            while(sum>k){
                sum=sum-arr[left];
                left++;
            }
            if(sum==k){
                maxLength=Math.max(maxLength,right-left+1);
            }
        }
        System.out.println("Longest SubArray is "+maxLength);
    }
}
