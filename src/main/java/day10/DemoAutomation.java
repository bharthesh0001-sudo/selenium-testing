package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DemoAutomation {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
       driver.get("https://www.google.com/");
       driver.manage().window().maximize();
        WebElement x=driver.findElement(By.name("q"));
        x.sendKeys("chat gpt"+ Keys.ENTER);



        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[normalize-space()='Chat with ChatGPT AI']")
                )
        );

        element.click();





    }
}
