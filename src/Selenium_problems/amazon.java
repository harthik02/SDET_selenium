package Selenium_problems;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class amazon {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		WebElement myweb = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox"))
		);

		myweb.sendKeys("air fryer under 3000");
		myweb.sendKeys(Keys.ENTER); 
		Thread.sleep(2000);
		
		WebElement firstProduct = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(By.id("a-autoid-3-announce"))
		);

		firstProduct.click();
		Thread.sleep(2000);
		WebElement cart = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(By.id("nav-cart-text-container"))
		);

		cart.click();
		Thread.sleep(3000);
		WebElement checkout = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(By.id("proceed-to-checkout-action"))
		);

		checkout.click();
		Thread.sleep(3000);
		
		driver.quit();
		
	}

}
//proceed-to-checkout-action