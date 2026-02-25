package Selenium_problems;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframes {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/frames");
        driver.manage().window().maximize();

        // Step 1: switch to iframe
        driver.switchTo().frame("frame1");

        // Step 2: locate editor body
        WebElement textArea = driver.findElement(By.id("sampleHeading"));

        // Step 3: clear and type text
        textArea.clear();
        textArea.sendKeys("Selenium inside iframe");

        Thread.sleep(2000);

        // Step 4: switch back to main page
        driver.switchTo().defaultContent();

        driver.quit();
    }
}

