package strings;

public class ReverseString
{
    static void main() {

        String word="Ashok Kalyan";
        String reverse=reverseString(word);
        System.out.println(reverse);
    }

    public static String reverseString(String word){
        String reverse="";
        for(int i=0;i<word.length();i++){
         reverse=word.charAt(i)+reverse;
        }
        return reverse;
    }
}
