package Day1;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static java.time.Duration.*;

public class SeleniumDay1 {


    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");

        String title = driver.getTitle();
        System.out.println(title);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.quit();

        //css selector or classname
        //classname--tagname.classname or .classname
        //id-- tagname#id
        //tagname[attribute='value']
        //parentTagname/childTagName
        //button[contain(@class,'submit')] --Regex this is in case of xpath
        //in case of css selector--suppose in some case the attributes changes like 4 characters in the end changes
        // in that case <input type="password" --- and pass remains same and word changes
        //then for css selector input[type='password'] --in deal case
        //here input[type*='pass']

        driver.get("https://google.com/ncr");
        driver.findElement(By.name("q")).sendKeys("cheese" + Keys.ENTER);
// Initialize and wait till element(link) became clickable - timeout in 10 seconds
        WebElement firstResult = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//a/h3")));
// Print the first result
        System.out.println(firstResult.getText());


    }

}
