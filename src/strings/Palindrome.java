package strings;

public class Palindrome {

    static void main() {
        String str="madam1";
        boolean palindrome=palindrome(str);
        if(palindrome) {
            System.out.println("Palinddrome...");
        }else {
            System.out.println("Not Palinddrome...");

        }
    }


    public static boolean palindrome(String str){
        str=str.toLowerCase();
        String rev="";
        boolean isPalindrome=false;
        for (int i=0;i<str.length();i++){

            rev=str.charAt(i)+rev;
        }

        if (str.equals(rev)){
            isPalindrome=true;

        }
       return isPalindrome;

    }
}
