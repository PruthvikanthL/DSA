package array;

public class MajorityOfElementsGreterthanNBy2timesBrute {
    public static void main(String[] args) {

        int[] arr = {2,2,2,3,3,2,1,1};
        int n = arr.length;

        for(int i = 0; i < n; i++){
            int count = 0;

            for(int j = 0; j < n; j++){
                if(arr[j] == arr[i]){
                    count++;
                }
            }

            if(count >= n / 2){
                System.out.println(arr[i]);
                return;
            }
        }
    }
}
