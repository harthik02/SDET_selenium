package Selenium_problems;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class tables {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/tables");

        // get all rows
        List<WebElement> rows = driver.findElements(By.cssSelector("#table1 tbody tr"));

        // loop each row
        for(WebElement row : rows) {

            // get columns of current row
            List<WebElement> cols = row.findElements(By.tagName("td"));

            // check last name
            if(cols.get(0).getText().equals("Smith")) {

                // print email column
                System.out.println("Email of Smith: " + cols.get(2).getText());
                break;
            }
        }

        driver.quit();
    }
}
