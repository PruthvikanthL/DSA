public class Linersearch {
    public static void main(String[] args) {
     search search=new search();
     int[] testarr={3,5,7,8,10,11};
        int found=search.searching(testarr,22);
        if(found!=-1){
            System.out.println("The searching element found at"+found);
        }
        else{
            System.out.println("The seaching element not found");
        }
    }
}
class search{
    public int searching(int[] arr,int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}