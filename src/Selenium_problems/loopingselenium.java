package Selenium_problems;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class loopingselenium {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com");

        List<WebElement> links = driver.findElements(By.tagName("a"));

        for(WebElement link : links) {

            String text = link.getText();


            if(text.equalsIgnoreCase("Form Authentication")) {
                link.click();
                break; 
            }
        }

        Thread.sleep(2000);

        String url = driver.getCurrentUrl();

        if(url.contains("login")) {
            System.out.println("Navigation PASS");
        } else {
            System.out.println("Navigation FAIL");
        }

        driver.quit();
    }
}
