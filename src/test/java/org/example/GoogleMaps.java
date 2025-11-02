package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.webdriver.WebDriverBrowser;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class GoogleMaps {

    @Test
    public void distanceBetweenNoidaAndDelhi()
    {
        ChromeOptions chromeOptions = new ChromeOptions();
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(35));

        driver.get("https://www.google.com/maps/");

        driver.manage().window().maximize();
        WebElement searchBox= driver.findElement(By.id("searchboxinput"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("searchboxinput")));
        searchBox.sendKeys("Delhi");

        //button[@id='searchbox-searchbutton']
        WebElement searchButton = driver.findElement(By.xpath("//button[@id='searchbox-searchbutton']"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='searchbox-searchbutton']")));
        searchButton.click();

        WebElement getDirectionsButton = driver.findElement(By.xpath("//div[normalize-space()='Directions']"));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[normalize-space()='Directions']")));
        getDirectionsButton.click();


        By locator = By.xpath("//input[@placeholder='Choose starting point, or click on the map...']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        WebElement myLocation= driver.findElement(locator);
        myLocation.sendKeys("Noida");


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='directions-searchbox-0']//button[@aria-label='Search']")));
        WebElement searchButton2= driver.findElement(By.xpath("//div[@id='directions-searchbox-0']//button[@aria-label='Search']"));
        searchButton2.click();

                //click on the first result
        By distanceLocator = By.xpath("(//div[contains(text(),'48.3 km')])[1]");
        wait.until(ExpectedConditions.elementToBeClickable(distanceLocator));
        String distance =  driver.findElement(distanceLocator).getText();

        System.out.println("The distance is " + distance);

        driver.quit();
    }
}
