package strings;

class ReverseEachWordOfString {
    public static void main(String[] args) {
        String str="Hi Hello How Are You";
        String result=reverseEachWordOfString(str);
        System.out.print(result);
    }

    public static String reverseEachWordOfString(String str){

        String words[]=str.split(" ");
        String result="";
        for(int i=0;i<words.length;i++){
            String rev="";
            String word=words[i];
            for(int j=0;j<word.length();j++){
                rev=word.charAt(j)+rev;
            }
            result=result+rev+" ";

        }
        return result;
    }
}