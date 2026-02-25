package Selenium_problems;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class Thirdcode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.edge.driver",
				"C:\\Users\\DELL\\Desktop\\Selenium_Integrations\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.google.com/");
		String title = driver.getTitle();
		if(title.toLowerCase().contains("google")) {
			System.out.println("Test passed");
		}else {
			System.out.println("Test failed");
		}
			driver.quit();
	
	
	}

}
