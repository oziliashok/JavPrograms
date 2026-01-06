package numbers;

public class Prime1ToN {
    static void main() {
        int n = 100;

        for (int i = 1; i <=n; i++) {
            boolean isPrime=true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    isPrime=false;
                    break;
                }
            }
            if(isPrime){
                System.out.print(i+", ");
            }
        }
    }
}

