package numbers;

public class FibonacciSeries {
    static void main() {
        int num1 = 0, num2 = 1, n = 10;
        System.out.print("Fibonacci series : " + num1 + ", " + num2);

        for (int i = 2; i < n; i++) {
            int num3 = num1 + num2;
            System.out.print(", " + num3);
            num1 = num2;
            num2 = num3;

        }
    }
}
