package array;

public class MissingValueBySum {
    //its only works for natural numbers which is starting from 1 its not works for another like if we give 22,26,28,30 i.e 24 is missing
    // if we do that naturalsum=15 then arraysum=106 then missing = 15-106 i.e -96 it was invalid for this type of things we need to do in
    //another was see the code RandomMissingValues
    public static void main(String[] args) {
        int[] arr=new int[5];
        arr[0]=1;
        arr[1]=2;
        arr[3]=4;
        arr[4]=5;
        int n=arr.length;
        int arraysum=0;
        int naturalsum=n*(n+1)/2;
        for(int i=0;i<=n-1;i++){
            arraysum=arraysum+arr[i];
        }
        int missingvalue=naturalsum-arraysum;
        System.out.println("The missing value is "+missingvalue);
    }
}
