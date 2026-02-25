package Selenium_problems;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;

public class checkurl {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		WebElement web1=driver.findElement(By.id("username"));
		web1.sendKeys("tomsmith");
		WebElement web2=driver.findElement(By.id("password"));
		web2.sendKeys("SuperSecretPassword!");
		web2.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		
		WebElement web4=driver.findElement(By.className("icon-2x icon-signout"));
		web4.click();
		Thread.sleep(2000);
	}

}
