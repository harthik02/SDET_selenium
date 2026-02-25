package Selenium_problems;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class sixthcode {

    public static void main(String[] args) throws InterruptedException {

    	System.setProperty("webdriver.chrome.driver",
    			"C:\\Users\\DELL\\Desktop\\Selenium_Integrations\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
 

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Selenium interview questions");
        searchBox.sendKeys(Keys.ENTER);
        Thread.sleep(2000);
        Actions act = new Actions(driver);

        act.sendKeys(Keys.PAGE_DOWN).perform();
        act.sendKeys(Keys.PAGE_UP).perform();
        driver.quit();
}
}
