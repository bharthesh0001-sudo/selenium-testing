package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropdown {
    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://www.globalsqa.com/demo-site/select-dropdown-menu/#google_vignette");
        WebElement dropdown=driver.findElement(By.tagName("select"));

        Select select=new Select(dropdown);
        select.selectByVisibleText("India");
       // select.selectByIndex(1);

    }
}
