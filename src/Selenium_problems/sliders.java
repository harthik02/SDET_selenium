package Selenium_problems;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;
public class sliders {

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
		Thread.sleep(2000);
		WebElement slider = driver.findElement(By.cssSelector(".s-slider-container"));
		Actions act = new Actions(driver);
		act.clickAndHold(slider)
		   .moveByOffset(0, 40)  
		   .release()
		   .perform();
		
		driver.quit();
	}

}
