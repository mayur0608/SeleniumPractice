package ExceptionHandling;

import java.util.HashMap;
import java.util.Map;

public class PrintRepeatableChar {

    public static void main(String[] args) {

        String str= "We are doing Java questions";

        str=str.toLowerCase().replaceAll(" ","");

        Map<Character,Integer> map =new HashMap<>();
        for(char c:str.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(Map.Entry<Character,Integer>entry:map.entrySet()){
         if(entry.getValue()>=3){
             System.out.println("the duplicate characters are "+ entry.getKey()+ " and the value is: " + entry.getValue());
         }
        }

    }
}
