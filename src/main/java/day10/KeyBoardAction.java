package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class KeyBoardAction {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.google.com/");

        driver.manage().window().maximize();


      //WebElement search1= driver.findElement(By.name("q"));
      WebElement menu =driver.findElement(By.xpath("//div[@class='k1zIA rSk4se']//*[name()='svg']"));

        Actions acc=new Actions(driver);
        acc.moveToElement(menu).click().perform();


        //acc.sendKeys(search1,"hello").sendKeys(Keys.ENTER).perform();


        //acc.sendKeys("hiiiiii").perform();

       // acc.sendKeys(Keys.ENTER).perform();

       // key.sendKeys("porsche");

       // key.sendKeys(Keys.ENTER);


    }
}
