package array;

public class ZerosOnesTwosSortingBetter {
    public static void main(String[] args) {
        int[] arr={0,0,0,1,0,1,0,1,2,1,0,1,1,0,2};
        int cat=0,cat1=0,cat2=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                cat++;
            }
            else if(arr[i]==1){
                cat1++;
            }
            else{
                cat2++;
            }
        }
        for(int i=0;i<cat-1;i++){
            arr[i]=0;
        }
        for(int i=cat;i<cat+cat1-1;i++){
            arr[i]=1;
        }
        for(int i=cat+cat1;i<arr.length;i++){
            arr[i]=2;
        }
        for(int a:arr){
            System.out.print(a+" ");
        }

    }
}
