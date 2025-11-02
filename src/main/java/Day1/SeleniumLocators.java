package Day1;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SeleniumLocators {
@Test
    public void Navigate(){
      //  WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice");
        System.out.println(driver.findElement(By.xpath("//button[@Class='btn btn-primary'][1]")).getText());
        System.out.println(driver.findElement(By.xpath("//button[@Class='btn btn-primary'][1]/following-sibling::button[1]")).getText());

}

}
