package Selenium_problems;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class indexandvalue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/dropdown");
		WebElement myweb = driver.findElement(By.id("dropdown"));
		Select myselect = new Select(myweb);
		myselect.selectByValue("1");
		String selected = myselect.getFirstSelectedOption().getText();
        System.out.println("Selected option: " + selected);
        if(myselect.isMultiple()) {
        	System.out.println("yes there are multiple selected options");
        }else {
        	System.out.println("yes there are not multiple selected options");
        }
        driver.quit();
        
	}

}
