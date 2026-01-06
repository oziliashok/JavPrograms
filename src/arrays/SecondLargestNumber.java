package arrays;

import java.util.Arrays;

public class SecondLargestNumber {

    public static int secondLargestNum(int arr[]) {

        int temp = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr[arr.length - 2];

    }

    static void main() {

        int[] arr = {1, 3, 5, 7, 9, 11, 2, 4};
        int secondLarge = secondLargestNum(arr);
        System.out.println(secondLarge);
    }
}
