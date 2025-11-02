package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

public class Complexcases {

    @Test
    public void testFunctionality()
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/");

        List<WebElement> products =driver.findElements(By.cssSelector("h4.product-name"));

        /*for (WebElement product:products)
             {
                 if(product.getText().contains("Cucumber")){
                     driver.findElement(By.xpath("//button[text()='ADD TO CART']")).click();
                     break;

                 }
        }*/
        int j =0;
        String[] itemsNeeded={"Cucumber", "Brocolli"};
        List itemsNeededList= Arrays.asList(itemsNeeded);
        for(int i=0;i<products.size();i++){
            //String product = products.get(i).getText().split(" -")[0].trim();
            String[] name = products.get(i).getText().split(" -");
            String formattedName= name[0].trim();
            if(itemsNeededList.contains(formattedName))
            {
                driver.findElements(By.xpath("//div[@class='product-action']")).get(i).click();
                j++;
                if(j==3)
                    break;
            }
        }
    }
}
