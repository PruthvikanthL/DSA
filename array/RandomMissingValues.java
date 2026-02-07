package array;

public class RandomMissingValues {
    public static void main(String[] args) {
        int[] arr = {51, 52,53, 54}; // missing 24

        int n = arr.length + 1; // one number missing
        int diff = arr[2] - arr[1]; // common difference

        int first = arr[0];
        int last = first + diff * (n - 1);//
        System.out.println(last);
        int expectedSum = n * (first + last) / 2;

        int actualSum = 0;
        for (int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }

        int missing = expectedSum - actualSum;
        System.out.println("Missing value is " + missing);
    }
}
