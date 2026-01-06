package strings;

public class CountVowelsConsonents {
    static void main() {
        String str = "India is my country";
        int vowels = 0, cons = 0;
        str = str.toLowerCase();
        for (char c:str.toCharArray()) {
            if ("aeiouAEIOU".indexOf(c) != -1) {
                vowels++;
            } else if (Character.isLetter(c)) {
                cons++;
            }
        }
        System.out.println(cons+": cons <---> vowels :"+vowels);


    }
}
