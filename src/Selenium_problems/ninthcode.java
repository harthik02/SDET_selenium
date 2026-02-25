package Selenium_problems;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ninthcode {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		WebElement myweb = driver.findElement(By.name("q"));
		myweb.sendKeys("OpenAi");
		myweb.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		String myTitle =driver.getTitle();
		if(myTitle.contains("OpenAi")) {
			System.out.println("PASS");
		}else {
			System.out.println("FAIL");
		}
		driver.quit();
	}

}
