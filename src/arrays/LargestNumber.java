package arrays;

public class LargestNumber {
    static void main() {
        int[] arr = {1, 3, 5, 7, 9};
        int largest=arr[0];
        for (int num : arr) {
            if (num > largest) {
                largest = num;
            }
        }
        System.out.println(largest);
    }
}
