package array;

import java.util.HashMap;

public class LongestSubArraywithSumKusingHashing {
    public static void main(String[] args) {
        int[] arr={-2,-3,4,-1,-2,1,5,-3};
        int k=7;
        int sum=0,maxLength=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            if(map.containsKey(sum-k)){
                int len=i - map.get(sum-k);
                maxLength=Math.max(maxLength,len);
            }
            map.put(sum,i);
        }
        System.out.println("Logest subarray is "+maxLength);
    }
}
