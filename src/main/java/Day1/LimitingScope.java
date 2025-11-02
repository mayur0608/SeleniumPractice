package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.Iterator;
import java.util.Set;

public class LimitingScope {

    @Test
    public void limitScope() throws InterruptedException {
        WebDriver driver= new ChromeDriver();

        driver.get("http://qaclickacademy.com/practice.php");

        System.out.println(driver.findElements(By.tagName("a")).size());

        //to get all the links in the footer section
        WebElement footerDriver= driver.findElement(By.id("gf-BIG"));
        System.out.println(footerDriver.findElements(By.tagName("a")).size());

        WebElement columnDriver= driver.findElement(By.xpath("//table//tbody/tr/td[1]/ul"));
        int linkSize=columnDriver.findElements(By.tagName("a")).size();
        System.out.println( linkSize);

        //click on each link and check if pages are opening

        for (int i = 1; i < linkSize; i++) {

            String clickOnlinkTab = Keys.chord(Keys.COMMAND, Keys.ENTER);
            columnDriver.findElements(By.tagName("a")).get(i).sendKeys(clickOnlinkTab);
            Thread.sleep(5000);
        }
           Set<String> windows= driver.getWindowHandles();
           Iterator<String> it = windows.iterator();
           while(it.hasNext())
           {

               driver.switchTo().window(it.next());
               driver
               .getTitle();
           }
        }
    }



