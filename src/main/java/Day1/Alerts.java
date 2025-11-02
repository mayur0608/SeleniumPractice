package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Alerts {
    @Test
    public void handleAlerts() throws InterruptedException {

        String text="Mayur";
        WebDriver driver= new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@id='name']")).sendKeys(text);
        driver.findElement(By.id("alertbtn")).click();

        String alertText= driver.switchTo().alert().getText();
        System.out.println(alertText);
        if(alertText.contains(text))
        {
            System.out.println("name is present");
        }

        driver.switchTo().alert().accept();

        driver.findElement(By.id("confirmbtn")).click();

        String alertText1= driver.switchTo().alert().getText();
        System.out.println(alertText1);


        driver.switchTo().alert().dismiss();
    }
}
