//package Streams;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//public class WebTableSorting {
//
//    @Test
//    public void sort()
//    {
//
//        //WebDriver driver =new ChromeDriver();
//        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
//
//
//        //click on the column
//        driver.findElement(By.xpath("//span[normalize-space()='Veg/fruit name']")).click();
//        // or use //tr//th[1]
//
//        //grab all elements
//        List<WebElement> veggiesNames= driver.findElements(By.xpath("//tr/td[1]"));
//
//        List<String> originalList=veggiesNames.stream().map(s->s.getText()).collect(Collectors.toList());
//
//        //sort
//        List<String> sortedList= originalList.stream().sorted().collect(Collectors.toList());
//
//
//        Assert.assertTrue(originalList.equals(sortedList));
//        List<String> price;
//        do {
//
//            List<WebElement> rows= driver.findElements(By.xpath("//tr/td[1]"));
//
//            price = rows.stream().filter(s -> s.getText().contains("Rice")).
//                    map(s -> getPriceVeggie(s)).collect(Collectors.toList());
//
//            price.forEach(s -> System.out.println(s));
//
//            if (price.size() < 1) {
//                driver.findElement(By.cssSelector("a[aria-label='Next']")).click();
//            }
//        }while(price.size()<1);
//
//
//    }
//    @Test
//    private static String getPriceVeggie(WebElement s) {
//
//      String priceValue=  s.findElement(By.xpath("following-sibling::td[1]")).getText();
//        return priceValue;
//    }
//    //scan the name column with getText() ->Rice and then print the price of the item
//
//
//}
