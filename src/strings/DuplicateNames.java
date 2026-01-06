package strings;

public class DuplicateNames {
    static void main() {
        String str = "hai hello hai how are you how";
        str = str.toLowerCase();
        int count = 0;
        String words[] = str.split(" ");
        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    count++;
                    System.out.println(words[i]);

                }

            }

        }
        System.out.println("Duplicates count is : "+count);

    }
}
