package ExceptionHandling;

public class VowelPrevious {

    public static void main(String[] args) {
        String input = "My country India";
        String output = previousCharAscii(input);
        System.out.println(output);
    }

    public static String previousCharAscii(String str) {
        char[] chars = str.toCharArray();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < chars.length; i++) {
            if(isVowel(chars[i]) && i>0){
                char previousChar=chars[i-1];
                result.setLength(result.length() - 1);
                result.append((int) previousChar);

                result.append(chars[i]);
            }
            else result.append(chars[i]);

        }
        return result.toString();
    }


    public static boolean isVowel(char c){
        // Check if the character is a vowel (both lowercase and uppercase)
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
                c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }
}
