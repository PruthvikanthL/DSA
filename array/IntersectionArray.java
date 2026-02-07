package array;

public class IntersectionArray {
    public static void main(String[] args) {
        int[] arr1={2,4,5,6,7,8,9};
        int[] arr2={2,5,6,7,8,9,10};
        int n1=arr1.length;
        int n2=arr2.length;
        int[] intersection=new int[n1+n2];
        int i=0,j=0,k=0;
        while(i<n1&&j<n2){
            if(arr1[i]<arr2[j]){
                i++;
            }
            else if(arr2[j]<arr1[i]){
                j++;
            }
            else{
                intersection[k++]=arr1[i];
                i++;
                j++;
            }
        }
        for(int a:intersection){
            if(a!=0) {
                System.out.print(a + " ");
            }
        }
    }
}
