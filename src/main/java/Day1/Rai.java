package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Rai {
@Test
    public  void dynamicpassword() throws InterruptedException {

       // System.setProperty("webdriver.chrome.driver","C:\\Tools\\Driver\\chromedriver_win32\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        Thread.sleep(2000);
        driver.get("https://rahulshettyacademy.com/locatorspractice/");

        driver.manage().window().maximize();

        driver.findElement(By.cssSelector(".forgot-pwd-container")).click();

        Thread.sleep(2000);

        driver.findElement(By.cssSelector("button[class*= 'reset']")).click();

        Thread.sleep(2000);

        String password = driver.findElement(By.cssSelector(".infoMsg")).getText();

        String [] extractpassword = password.split("'");
        String [] password1 =extractpassword[1].split("'");
        String password2= password1[0];
        //System.out.println(password2);

        if(password2.equals("rahulshettyacademy")) {

        System.out.println("The password is " +password2);

          }}

    }

