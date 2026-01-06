package numbers;

public class PrimeNumberCheck {

    static void main() {
//        int n=9;
        int n=11;
        boolean isPrime=true;
        for(int i=2;i<n;i++){
           if(n%i==0){
              isPrime=false;
              break;
           }
        }
        if (isPrime){
            System.out.println(isPrime);
        }else {
            System.out.println(isPrime);

        }
    }
}
