package ExceptionHandling;

public class LongestSubstring {
    public static void main(String[] args) {
String s="aparna";

        System.out.println(lengthOfLongestSubstring(s));
    }

    public static int lengthOfLongestSubstring(String s){
        int maxLength=0;
        for(int right=0,left=0;right<s.length();right++){
            int indexOfLocationOfFirstAppearanceInSubstring=s.indexOf(s.charAt(right),left);
            if(indexOfLocationOfFirstAppearanceInSubstring!=right){
                left=indexOfLocationOfFirstAppearanceInSubstring+1;
            }
            maxLength= Math.max(maxLength,right-left+1);


        }
        return maxLength;
    }
}
