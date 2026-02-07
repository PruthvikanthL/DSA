package array;

public class UnionOfTwoArrays {
    public static void main(String[] args) {
        int[] arr1={1,3,4,5,7,8,9,11};
        int[] arr2={1,3,4,6,7,8,9,10,12};
        int n1=arr1.length;
        int n2=arr2.length;
        int[] unionarr=new int[n1+n2];
        int i=0,j=0,k=0;
        while(i<n1&&j<n2){
            if(arr1[i]<arr2[j]){
                if(k==0||unionarr[k-1]!=arr1[i]){
                    unionarr[k++]=arr1[i];
                }
                i++;
            }
            else if(arr1[i]>arr2[j]){
                if(k==0||unionarr[k-1]!=arr2[j]){
                    unionarr[k++]=arr2[j];
                }
                j++;
            }
            else{
                // if equal
                if(k==0||unionarr[k-1]!=arr1[i]){
                    unionarr[k++]=arr1[i];

                }
                i++;
                j++;
            }
        }
        while(i<n1){
            if(k==0||unionarr[k-1]!=arr1[i]){
                unionarr[k++]=arr1[i];
                i++;

            }
        }
        while(j<n2){
            if(k==0||unionarr[k-1]!=arr2[j]){
                unionarr[k++]=arr2[j];
                j++;
            }
        }
        for(int a:unionarr){
            if(a!=0){
            System.out.print(a+" ");}
        }

    }
}
