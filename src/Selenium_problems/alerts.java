package Selenium_problems;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class alerts {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		WebElement myalert= driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button"));
		myalert.click();
		Alert a = driver.switchTo().alert();
		a.accept();
		WebElement myweb2= driver.findElement(By.id("result"));
		String message= myweb2.getText();
		System.out.println(message);
		
		driver.quit();
}
}