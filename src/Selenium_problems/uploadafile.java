package Selenium_problems;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class uploadafile {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/upload");
        WebElement upload = driver.findElement(By.id("file-upload"));
        upload.sendKeys("C:\\Users\\DELL\\Desktop\\bulk diet plan.pdf");
        driver.findElement(By.id("file-submit")).click();
        System.out.println("File uploaded successfully");
        driver.quit();
    }
}

