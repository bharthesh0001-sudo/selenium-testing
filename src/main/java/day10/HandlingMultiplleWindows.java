package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class HandlingMultiplleWindows {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://vinothqaacademy.com/multiple-windows/");




        //parent window
        String parentWindow=driver.getWindowHandle();
        //click to open new window
        WebDriverWait wt=new WebDriverWait(driver, Duration.ofSeconds(5));
        wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("button1"))).click();

        // driver.findElement(By.id("button1")).click();
        Set<String> windows=driver.getWindowHandles();// get alll window handles

        for (String win:windows){
            if (!win.equals(parentWindow)){
                driver.switchTo().window(win);
                System.out.println(driver.getTitle());
            }
        }






    }
}
