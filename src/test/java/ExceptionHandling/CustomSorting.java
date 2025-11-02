package ExceptionHandling;

import java.util.Arrays;

public class CustomSorting {
    public static void main(String[] args) {
        String input = "aBcA1bC2";

        String output= customSort(input);
        System.out.println(output);

    }

    public static String customSort(String input) {

        StringBuilder sbL = new StringBuilder();

        StringBuilder sbU = new StringBuilder();
        StringBuilder sbD = new StringBuilder();

        for(char c:input.toCharArray()){
            if(Character.isLowerCase(c)){
                sbL.append(c);

            }
            if (Character.isUpperCase(c)) {
                sbU.append(c);
            }
            if (Character.isDigit(c)){
                sbD.append(c);
            }
        }
        char[] lowerCase= sbL.toString().toCharArray();
        char[] UpperCase= sbU.toString().toCharArray();
        char[] digits= sbD.toString().toCharArray();

        Arrays.sort(lowerCase);
        Arrays.sort(UpperCase);
        Arrays.sort(digits);

        Arrays.toString(lowerCase);
        Arrays.toString(UpperCase);
        Arrays.toString(digits);
        return new String(lowerCase)+ new String(UpperCase)+ new String(digits);
    }
}
