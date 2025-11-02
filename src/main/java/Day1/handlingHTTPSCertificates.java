//package Day1;
//
//import org.openqa.selenium.Proxy;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.testng.annotations.Test;
//
//public class handlingHTTPSCertificates {
//    @Test
//    public void handle()
//    {
//
//        ChromeOptions options= new ChromeOptions();
//        options.setAcceptInsecureCerts(true);
//        options.addExtensions();
//
//        Proxy proxy =new Proxy();
//        proxy.setHttpProxy("ipaddress:4444"); //example
//        options.setCapability("proxy",proxy);
//        WebDriver driver = new ChromeDriver(options);
//        driver.get("https://expired.badssl.com/");
//        System.out.println(driver.getTitle());
//    }
//}
