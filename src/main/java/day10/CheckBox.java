package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public class CheckBox {
    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.get("https://demoqa.com/checkbox?utm_source=chatgpt.com");


        Wait<WebDriver> wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(3)).
                pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);

        WebElement checkbox=driver.findElement(By.xpath("//span[@aria-label='Select Home']"));

        if (!checkbox.isSelected()){
            checkbox.click();
        }
        System.out.println(checkbox.isSelected());


        List <WebElement>  check=driver.findElements(By.id("jajaj"));
        for (WebElement wb:check){
            String value =wb.getAttribute("value");
            System.out.println(wb);
            if (value.equals("Football")){
                wb.click();
                break;
            }
        }


         






    }
}
