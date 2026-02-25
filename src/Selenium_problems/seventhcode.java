package Selenium_problems;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class seventhcode {
	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.selenium.dev/");
        Actions act = new Actions(driver);

        act.sendKeys(Keys.PAGE_DOWN).perform();
        Thread.sleep(1000);
        act.sendKeys(Keys.PAGE_DOWN).perform();
        Thread.sleep(1000);
        act.sendKeys(Keys.PAGE_UP).perform();
        Thread.sleep(2000);
        driver.quit();

}
}
