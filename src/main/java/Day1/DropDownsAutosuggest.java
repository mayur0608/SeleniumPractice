//package Day1;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.Test;
//
//import java.util.List;
//
//public class DropDownsAutosuggest {
//@Test
//    public void DropDowns_Auto() throws InterruptedException {
//
//        WebDriver driver =new ChromeDriver();
//        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
//        Thread.sleep(2000);
//        driver.manage().window().maximize();
//
//        driver.findElement(By.id("autosuggest")).sendKeys("United");
//        Thread.sleep(2000);
//
//        List<WebElement> options  = driver.findElements(By.xpath("//li[@class='ui-menu-item']/a"));
//
//        for(WebElement option:options){
//            if(option.getText().equalsIgnoreCase("United Arab Emirates")){
//                option.click();
//                break;
//            }
//        }
//    }
//
//
//
//}
