//package Streams;
//
//import org.testng.annotations.Test;
//
//import java.sql.SQLOutput;
//import java.util.ArrayList;
//import java.util.stream.Collectors;
//
//public class NumberOfNamesWithA {
//    @Test
//    public void regular(){
//
//        ArrayList<String> names = new ArrayList<String>();
//
//        names.add("Abhijeet");
//        names.add("Akshay");
//
//        names.add("Mayur");
//        names.add("Anshika");
//
//        names.add("Shiva");
//        int count=0;
//        for (int i = 0; i < names.size(); i++) {
//            String actualName=names.get(i);
//            if(actualName.startsWith("A")){
//                count++;
//            }
//
//        }
//        System.out.println("The count through regular is " + count);
//        //return count;
//    }
//    @Test
//    public void streamFilter()
//    {
//        ArrayList<String> names1 = new ArrayList<String>();
//
//        names1.add("Abhijeet");
//        names1.add("Akshay");
//
//        names1.add("Mayur");
//        names1.add("Anshika");
//
//        names1.add("Shiva");
//
//        long countStream= names1.stream().filter(a -> a.startsWith("A")).count();
//
//        System.out.println("The count through StreamFilter is " + countStream);
//
//
//        //names1.stream().filter(s->s.length()>4).forEach(s-> System.out.println(s));
//        //to limit results
//        names1.stream().filter(a->a.length()>6).limit(2).forEach(a-> System.out.println(a));
//    }
//
//    //maps concept
//
//}
