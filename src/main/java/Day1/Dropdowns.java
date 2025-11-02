package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Dropdowns {

    @Test
    public void tryDrop() throws InterruptedException {
        WebDriver driver =new ChromeDriver();
        driver.get("https://www.spicejet.com");
        Thread.sleep(7000);
        driver.manage().window().maximize();

        WebElement dropDown=driver.findElement(By.xpath("//div[@class='css-1dbjc4n']//div//div[@class='css-1dbjc4n r-14lw9ot r-11u4nky r-z2wwpe r-1phboty r-rs99b7 r-1loqt21 r-13awgt0 r-ymttw5 r-5njf8e r-1otgn73']//div[@class='css-1dbjc4n r-1awozwy r-18u37iz r-1wtj0ep']"));
        //driver.findElement(By.xpath("//div[@class='css-1dbjc4n']//div//div[@class='css-1dbjc4n r-14lw9ot r-11u4nky r-z2wwpe r-1phboty r-rs99b7 r-1loqt21 r-13awgt0 r-ymttw5 r-5njf8e r-1otgn73']//div[@class='css-1dbjc4n r-1awozwy r-18u37iz r-1wtj0ep']")).click();

        dropDown.click();
        Thread.sleep(2000);

        for(int i=0;i<3;i++){
            driver.findElement(By.xpath("//div[@data-testid='Adult-testID-plus-one-cta']")).click();
            Thread.sleep(2000);
        }
driver.findElement(By.xpath("//div[@data-testid='home-page-travellers-done-cta']")).click();
        System.out.println(dropDown.getText());
       // driver.quit();



    }
}
