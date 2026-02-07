package array;

public class MaximumSumSubarrayWithCondition {
    public static void main(String[] args) {
        //Here its following Kadane step-by-step like for beginners rule dude
        int[] arr={-2, -3, 4, -1, -2, 1, 5, -3};
        int currentSum=0,maxSum=0;
        boolean hasPositive=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                hasPositive=true;
            }
            currentSum+=arr[i];
            if(currentSum<0){
                currentSum=0;
            }
            maxSum=Math.max(maxSum,currentSum);
        }
        if(hasPositive){
            System.out.println("Maxisum sum is : "+maxSum);
        }
        else{
            System.out.println(0);
        }
    }
}
