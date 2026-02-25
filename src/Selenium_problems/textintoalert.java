package Selenium_problems;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
public class textintoalert {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		WebElement mywebalerts= driver.findElement(By.xpath("//button [text() = 'Click for JS Prompt']"));
		mywebalerts.click();
		Alert a = driver.switchTo().alert();
		a.sendKeys("Hello Selenium");
		a.accept();
		WebElement myweb2= driver.findElement(By.id("result"));
		String message= myweb2.getText();
		System.out.println(message);
		driver.quit();
	}

}
