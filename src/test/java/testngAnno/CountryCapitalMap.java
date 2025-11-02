package testngAnno;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

    public class CountryCapitalMap {

        public static void main(String[] args) {
            // Launch Chrome
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            // Navigate to the page
            driver.get("https://www.countries-ofthe-world.com/capitals-of-the-world.html");

            // Get all country cells (first column of table)
            List<WebElement> countries = driver.findElements(
                    By.xpath("//table[@class='two-column td-red']//tr/td[1]")
            );

            // Get all capital cells (second column of table)
            List<WebElement> capitals = driver.findElements(
                    By.xpath("//table[@class='two-column td-red']//tr/td[2]")
            );

            // Create map: Country → Capital
            Map<String, String> countryCapitalMap = new HashMap<>();

            int size = Math.min(countries.size(), capitals.size());

            for (int i = 0; i < size; i++) {
                String country = countries.get(i).getText().trim();
                String capital = capitals.get(i).getText().trim();
                countryCapitalMap.put(country, capital);
            }


            // Print the map
            for (Map.Entry<String, String> entry : countryCapitalMap.entrySet()) {
                System.out.println(entry.getKey() + " → " + entry.getValue());
            }

            // Cleanup
            driver.quit();
        }
    }


