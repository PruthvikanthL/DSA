package array;

import java.util.HashMap;

public class TwoSumProblem {
    public static void main(String[] args) {
        int[] arr={1,2,4,5,9};
        int target=6;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
           int a=arr[i];
           int more=target-a;
           if(map.containsKey(more)){
               System.out.println(map.get(more)+" "+i);
               return;
           }
           map.put(a,i);
        }
        System.out.println("NO");
    }
}
