package arrays;

public class DuplicateElements {
    static void main() {
        int arr[] = {1, 2, 3, 2, 7, 4, 5, 6, 4};
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + ",");
                }

            }
        }
    }
}
