import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class SeleniumDay1 {
    static WebDriver driver;
    @Test
    public void getPopulationCount(){
        //WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.get("https://www.worldometers.info/world-population/");
        driver.manage().window().maximize();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        String totalPopulation= "//div[@class='maincounter-number']";
        String todayData="//div[text()='Today']//parent::div//div//span[@class='rts-counter']";
        String thisYear="//div[text()='This Year']//parent::div//div//span[@class='rts-counter']";

        getPopulation(todayData);
        }

    public static void getPopulation(String locator){
           // System.out.println(driver.findElements(By.xpath(locator)).getText());
         List<WebElement> list=   driver.findElements(By.xpath(locator));
         for(WebElement e :list){
             System.out.println(e.getText());
         }
    }
}
