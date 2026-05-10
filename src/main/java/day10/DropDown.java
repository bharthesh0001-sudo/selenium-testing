package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

public class DropDown {
    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.get("https://www.google.com/");
        driver.findElement(By.name("q")).sendKeys("Ban");

        List<WebElement> options=driver.findElements(By.xpath("//span[normalize-space()='bangalore weather']"));
        for (WebElement option:options){
            if (option.getText().equals("bangalore weather")){
                option.click();
                break;
            }
        }



        




    }
}
