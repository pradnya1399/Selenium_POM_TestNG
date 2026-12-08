package TestNG_Assignments;

import net.bytebuddy.implementation.bytecode.Throw;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Scenario1 {

    WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void open_browser(String b){
        if (b.equals("chrome")){
            driver = new ChromeDriver();
        }
        else if(b.equals("edge")){
            driver= new EdgeDriver();
        }
        else {
            throw new IllegalArgumentException("invalid browser name " +b);
        }
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/");
    }

    @AfterMethod
    public void close_browser(){
        driver.quit();
    }

    @Test
    public void test1(){
        String title = driver.getTitle();
        Assert.assertEquals(title,"Automation Exercise");
    }

}
