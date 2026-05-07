package Prg;

import java.io.File;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Enquire {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.get("https://ishahomes.com");
        driver.manage().window().maximize();
        File dir = new File("./screenshots");
        if (!dir.exists()) dir.mkdir();

       Thread.sleep(6000); // wait for live popup to load
       // implicit wait for page load of all elements 
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
             
       // driver.findElement(By.xpath("//*[@id='livchat_close']")).click();
      //  System.out.println("Live popup closed on home page");
  
       // driver.findElement(By.xpath("//a[contains(text(),'Completed Projects')]")).click();
        driver.findElement(By.cssSelector(".nav-link")).click();
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000)");
        Thread.sleep(4000);
      
        
        TakesScreenshot ts1 = (TakesScreenshot) driver;
        FileHandler.copy(
                ts1.getScreenshotAs(OutputType.FILE),
                new File(dir, "OffersPage1.png"));
 
        System.out.println("Screenshot captured");
      
        List<WebElement> projects = driver.findElements(
            By.className("item-title")
        );

        System.out.println("Total completed projects: " + projects.size());
        System.out.println("First Five Completed Project Names:");

        int printed = 0;
        for (WebElement project : projects) {
            String name = project.getText().trim();

            if (!name.isEmpty()) {
                System.out.println(name);
                printed++;
            }

            if (printed == 5) {
                break;
            }
        }
     // Scroll down to Contact / Enquiry section
        JavascriptExecutor js2 = (JavascriptExecutor) driver;
        js2.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        Thread.sleep(4000);

     driver.findElement(By.linkText("Contact Us")).click();
     Thread.sleep(3000);

     JavascriptExecutor js1 = (JavascriptExecutor) driver;
     js1.executeScript("window.scrollBy(0,500)");
     Thread.sleep(2000);
        String email = driver.findElement(
                By.xpath("//a[contains(@href,'mailto')]")
        ).getText();
        System.out.println("Contact Email Address: " + email);

 
        TakesScreenshot ts = (TakesScreenshot) driver;
        FileHandler.copy(
                ts.getScreenshotAs(OutputType.FILE),
                new File(dir, "OffersPage.png"));
 
        System.out.println("Screenshot captured");
        
        driver.quit();
    }
}