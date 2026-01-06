package numbers;

public class Swap2Numbers {
    static void main() {
        int num1=10,num2=20;
        System.out.println("Before swap num1="+num1+",num2="+num2);
//=========== way1 ============
        num1=num1+num2;
        num2=num1-num2;
        num1=num1-num2;

// =========== way2 ===========
//        num1=num1*num2;
//        num2=num1/num2;
//        num1=num1/num2;


        System.out.println("After swap num1="+num1+",num2="+num2);

    }
}
