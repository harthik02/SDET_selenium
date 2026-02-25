package Selenium_problems;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class radiobutton {
	public static void main(String[] args) throws InterruptedException {



		        WebDriver driver = new ChromeDriver();
		        driver.get("https://demoqa.com/radio-button");
		        driver.manage().window().maximize();

		        WebElement yesLabel = driver.findElement(By.xpath("//label[@for='impressiveRadio']"));
		        yesLabel.click();

		        Thread.sleep(2000);


		        WebElement impressiveRadio = driver.findElement(By.id("impressiveRadio"));
		        WebElement yesRadio = driver.findElement(By.id("yesRadio"));

		        if(yesRadio.isSelected()|| impressiveRadio.isSelected()) {
		            System.out.println("YES radio button selected");
		        } else {
		            System.out.println("Selection failed");
		        }

		        String message = driver.findElement(By.className("text-success")).getText();
		        System.out.println("Displayed message: " + message);

		        driver.quit();
		    }

	}
