package Selenium_problems;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
public class practicequestion1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\DELL\\\\Desktop\\\\Selenium_Integrations\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Selenium interview questions");
        searchBox.sendKeys(Keys.ENTER);   // FIX

        Thread.sleep(2000);

        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        driver.quit();
    }
}
