package Selenium_problems;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class dropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/dropdown");
		WebElement myweb = driver.findElement(By.id("dropdown"));
		Select myselect = new Select(myweb);
		myselect.selectByVisibleText("Option 1");
		String selected = myselect.getFirstSelectedOption().getText();
        System.out.println("Selected option: " + selected);
        Thread.sleep(2000);
        driver.quit();
	}

}
