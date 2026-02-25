package Selenium_problems;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class windows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/browser-windows");
		String parent = driver.getWindowHandle();
		WebElement web1 = driver.findElement(By.id("tabButton"));
		web1.click();
		Set<String> Allwindows = driver.getWindowHandles();
		for(String handle : Allwindows) {
			if(!handle.equals(parent)) {
				driver.switchTo().window(handle);
				break;
				
			}
		}
		 String text = driver.findElement(By.id("sampleHeading")).getText();
	        System.out.println("New Window Text: " + text);
	        driver.close();
	        
	        driver.switchTo().window(parent);
	        
	        driver.quit();
	}

}
