package Selenium_problems;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class eleventh {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		WebElement username = driver.findElement(By.className("fa fa-2x fa-sign-in"));
		boolean usernamebox=username.isEnabled();
		if(usernamebox) {
			System.out.println("Login button is clickable ");
		}else {
			System.out.println(" Login button is disabled");
		}
		driver.quit();
	}

}
