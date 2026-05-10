package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();

        driver.get("https://demoqa.com/droppable");
        WebElement draging=driver.findElement(By.id("draggable"));
        WebElement target=driver.findElement(By.id("droppable"));


        Actions act1=new Actions(driver);
        act1.clickAndHold(draging).moveToElement(target).release().perform();




    }
}
