package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver=driver;
    }

    public void openLink(){
        //driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    public void getdetails(String user, String pass){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']"))).sendKeys(user);
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys(pass);
    }

    public void click_login()
    {
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    public boolean checkloginsuccess(){
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.equals("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index")){
            return  true;
        }
        else{
            return false;
        }
    }

    public boolean lookforalert(){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alt = wait.until(ExpectedConditions.alertIsPresent());
            String alertname = alt.getText();
            alt = driver.switchTo().alert();
            alt.accept();
            return true;
        }
        catch(TimeoutException e){
             return false;
        }
    }
}
