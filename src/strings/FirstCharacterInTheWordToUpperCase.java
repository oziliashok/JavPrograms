package strings;

class FirstCharacterInTheWordToUpperCase {
    public static void main(String[] args) {

        String input = "hello india";

        String[] words = input.split(" ");
        String result = "";
        for (int i = 0; i < words.length; i++) {

            String word = words[i];
            for (int j = 0; j < word.length(); j++) {
                char ch = word.charAt(j);
                if (j == 0) {
                    ch = Character.toUpperCase(ch);
                }
                result = result + ch;
            }
            result = result + " ";
        }

        System.out.print(result.trim());

    }
}