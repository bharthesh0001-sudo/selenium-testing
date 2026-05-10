package day10;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.google.common.io.Files;
import java.io.File;
import java.io.IOException;


public class Screenshot {
    public static void main(String[] args) throws IOException {
        WebDriver driver=new ChromeDriver();

        driver.get("https://www.porsche.com/middle-east/_india_/models/911/911-turbo-models/911-turbo-s/");

       /* driver.manage().window().maximize();
        TakesScreenshot ts=(TakesScreenshot) driver;
        File source=ts.getScreenshotAs(OutputType.FILE);
        File destination =new File("C:\\\\Users\\\\WIN\\\\OneDrive\\\\Documents\\\\screenshot.png");
        Files.copy(source,destination);
        System.out.println("Screenshot saved ");



        */




        TakesScreenshot sc= (TakesScreenshot) driver;
        File source1=sc.getScreenshotAs(OutputType.FILE);
        File desti=new File("C:\\\\\\\\Users\\\\\\\\WIN\\\\\\\\OneDrive\\\\\\\\Documents\\\\\\\\screenshot.png");
        Files.copy(source1,desti);
        System.out.println("tes");
        



    }
}
